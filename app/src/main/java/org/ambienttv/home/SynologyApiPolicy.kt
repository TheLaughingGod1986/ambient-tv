package org.ambienttv.home

/** Only accept NAS-advertised CGI paths within webapi, never another origin or traversal. */
object SynologyApiPolicy {
 fun path(value:String):String {
  require(value.matches(Regex("(?:[A-Za-z0-9_-]+/)*[A-Za-z0-9_-]+\\.cgi")))
  return value
 }
 /** A blank code or device is left out; [remember] asks the NAS for a device token that later replaces the code. */
 fun loginParams(user:String,password:String,otp:String,device:String,remember:Boolean):Map<String,String> {
  val params=linkedMapOf("account" to user,"passwd" to password,"session" to "SynologyPhotos","format" to "sid")
  if(otp.isNotBlank())params["otp_code"]=otp
  if(remember){params["enable_device_token"]="yes";params["device_name"]=SignInMemoryPolicy.DEVICE_NAME}
  if(device.isNotBlank())params["device_id"]=device
  return params
 }
 fun version(requested:Int,min:Int,max:Int):Int {require(min>=1 && max>=min);return requested.coerceIn(min,max)}
}
