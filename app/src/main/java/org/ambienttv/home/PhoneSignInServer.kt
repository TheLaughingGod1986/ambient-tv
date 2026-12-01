package org.ambienttv.home
import java.net.Inet4Address
import java.net.NetworkInterface
import java.net.ServerSocket
import java.net.Socket
/**
 * Runs only while the sign-in screen is open. Answers one path, a one-time code shown on the TV, and hands a
 * submitted form to [onSubmit], whose answer (what the TV says about the sign-in) is shown on the phone. Plain HTTP on the local network: the same trust as typing on a shared screen,
 * and stated on the TV. Nothing received is stored or logged here.
 */
class PhoneSignInServer(private val onSubmit:(String,String,String)->String) {
 private val code=PhoneSignInPolicy.code(java.security.SecureRandom())
 @Volatile private var socket:ServerSocket?=null
 @Volatile private var wrong=0
 /** The address to open on the phone, or null when the TV has no local network address or no free port. */
 fun start():String? {
  val host=localAddress() ?: return null
  val server=(8765..8769).firstNotNullOfOrNull{try{ServerSocket(it)}catch(_:Exception){null}} ?: return null
  socket=server
  Thread({
   while(!server.isClosed){
    val client=try{server.accept()}catch(_:Exception){break}
    try{client.soTimeout=5000;serve(client)}catch(_:Exception){}finally{try{client.close()}catch(_:Exception){}}
    if(wrong>=PhoneSignInPolicy.MAX_WRONG)stop()
   }
  },"phone-sign-in").apply{isDaemon=true}.start()
  return "http://$host:${server.localPort}/$code"
 }
 fun stop(){try{socket?.close()}catch(_:Exception){};socket=null}
 private fun localAddress():String? = try{
  NetworkInterface.getNetworkInterfaces().toList().filter{it.isUp && !it.isLoopback}.flatMap{it.inetAddresses.toList()}
   .firstOrNull{it is Inet4Address && it.isSiteLocalAddress}?.hostAddress
 }catch(_:Exception){null}
 private fun serve(client:Socket){
  val input=client.getInputStream();val head=java.io.ByteArrayOutputStream()
  // Read up to the blank line that ends the headers.
  while(head.size()<PhoneSignInPolicy.MAX_HEAD){
   val b=input.read();if(b<0)break
   head.write(b)
   val a=head.toByteArray();val n=a.size
   if(n>=4 && a[n-4]=='\r'.code.toByte() && a[n-3]=='\n'.code.toByte() && a[n-2]=='\r'.code.toByte() && a[n-1]=='\n'.code.toByte())break
  }
  val lines=String(head.toByteArray(),Charsets.ISO_8859_1).split("\r\n")
  val target=PhoneSignInPolicy.target(lines.firstOrNull().orEmpty())
  val out=client.getOutputStream()
  if(target==null || target.second!="/$code"){wrong++;out.write(PhoneSignInPolicy.response("404 Not Found","Not found"));out.flush();return}
  if(target.first=="GET"){out.write(PhoneSignInPolicy.response("200 OK",PhoneSignInPolicy.page()));out.flush();return}
  val length=PhoneSignInPolicy.contentLength(lines.drop(1))
  if(length<=0 || length>PhoneSignInPolicy.MAX_BODY){out.write(PhoneSignInPolicy.response("400 Bad Request",PhoneSignInPolicy.page("Please fill in the form.")));out.flush();return}
  val body=ByteArray(length);var read=0
  while(read<length){val n=input.read(body,read,length-read);if(n<0)break;read+=n}
  val fields=PhoneSignInPolicy.signIn(PhoneSignInPolicy.form(String(body,0,read,Charsets.UTF_8)))
  body.fill(0)
  if(fields==null){out.write(PhoneSignInPolicy.response("200 OK",PhoneSignInPolicy.page("Enter your username and password.")));out.flush();return}
  client.soTimeout=0
  val answer=onSubmit(fields.first,fields.second,fields.third)
  out.write(PhoneSignInPolicy.response("200 OK",PhoneSignInPolicy.result(answer)));out.flush()
 }
}
