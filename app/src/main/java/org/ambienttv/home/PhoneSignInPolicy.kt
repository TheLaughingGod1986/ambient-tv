package org.ambienttv.home
import java.net.URLDecoder
/**
 * Typing a password with a TV remote is slow, so the sign-in screen can also take it from a phone on the same
 * network: the TV shows a one-time address, the phone opens a small form there, and the form goes straight to
 * the TV. These are the parts of that exchange that need no network.
 */
object PhoneSignInPolicy {
 const val MAX_HEAD=8192
 const val MAX_BODY=4096
 const val MAX_WRONG=20
 private const val LETTERS="abcdefghjkmnpqrstuvwxyz23456789"
 /** A short one-time path, without characters that are easy to confuse when read off a TV. */
 fun code(random:java.util.Random)=(1..6).map{LETTERS[random.nextInt(LETTERS.length)]}.joinToString("")
 /** Method and path of a request line; null for anything but a plain GET or POST. */
 fun target(line:String):Pair<String,String>? {
  val parts=line.trim().split(" ")
  if(parts.size!=3 || parts[0] !in listOf("GET","POST") || !parts[2].startsWith("HTTP/1."))return null
  return parts[0] to parts[1].substringBefore('?')
 }
 fun contentLength(headers:List<String>):Int=headers.firstOrNull{it.startsWith("content-length:",true)}?.substringAfter(':')?.trim()?.toIntOrNull() ?: 0
 fun form(body:String):Map<String,String> = body.split('&').mapNotNull{
  val key=it.substringBefore('=',"");if(key.isEmpty())null else try{URLDecoder.decode(key,"UTF-8") to URLDecoder.decode(it.substringAfter('='),"UTF-8")}catch(_:Exception){null}
 }.toMap()
 /** The three fields, or null when the username or password is missing. */
 fun signIn(form:Map<String,String>):Triple<String,String,String>? {
  val user=form["u"].orEmpty().trim();val pass=form["p"].orEmpty()
  return if(user.isEmpty() || pass.isEmpty())null else Triple(user,pass,form["o"].orEmpty().trim())
 }
 private fun shell(body:String)="<!doctype html><html><head><meta charset=\"utf-8\"><meta name=\"viewport\" content=\"width=device-width,initial-scale=1\"><title>Ambient TV sign-in</title>"+
  "<style>body{font:18px system-ui,sans-serif;background:#0c1620;color:#fff;margin:0;padding:24px;max-width:480px}input,button{font:inherit;width:100%;box-sizing:border-box;padding:12px;margin:6px 0 16px;border-radius:8px;border:1px solid #567}button{background:#8de4ca;color:#0c1620;border:0;font-weight:600}p{color:#cdd}</style></head><body>"+body+"</body></html>"
 fun page(note:String="")=shell("<h2>Sign in to your NAS</h2>"+(if(note.isEmpty())"" else "<p><b>"+note+"</b></p>")+
  "<p>This goes straight to your TV over your home network. It is not sent anywhere else.</p>"+
  "<form method=\"post\" autocomplete=\"off\"><label>Synology username<input name=\"u\" autocapitalize=\"none\" autocorrect=\"off\" required></label>"+
  "<label>Password<input name=\"p\" type=\"password\" required></label><label>Verification code, only if you use one<input name=\"o\" inputmode=\"numeric\"></label><button>Sign in on the TV</button></form>")
 private fun escape(text:String)=text.replace("&","&amp;").replace("<","&lt;").replace(">","&gt;")
 /** What the TV said about the sign-in, with a way back to the form. */
 fun result(answer:String)=shell("<h2>Your TV says</h2><p><b>"+escape(answer)+"</b></p><p>If your account uses a verification code, enter the current code together with the password.</p><p><a href=\"\" style=\"color:#8de4ca\">Back to the form</a></p>")
 fun response(status:String,html:String):ByteArray {
  val body=html.toByteArray(Charsets.UTF_8)
  return ("HTTP/1.1 $status\r\nContent-Type: text/html; charset=utf-8\r\nContent-Length: ${body.size}\r\nCache-Control: no-store\r\nConnection: close\r\n\r\n").toByteArray(Charsets.US_ASCII)+body
 }
}
