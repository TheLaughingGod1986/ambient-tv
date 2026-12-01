package org.ambienttv.home
import android.content.Context
import org.json.JSONObject
/**
 * Optional: the NAS sign-in, kept only when the user ticks "Stay signed in", so photos keep
 * updating after the NAS restarts. Encrypted the same way as the session, under its own key.
 */
object SavedSignIn {
 private fun vault(c:Context)=Vault(c,"credential","ambient-tv-credential")
 fun has(c:Context)=vault(c).read()!=null
 fun clear(c:Context)=vault(c).clear()
 fun save(c:Context,base:String,user:String,password:String,device:String) {
  vault(c).save(base,JSONObject().put("u",user).put("p",password).put("d",device).toString())
 }
 /** Signs in again with the saved details and stores the new session. Null when nothing is saved for this NAS. */
 fun renew(c:Context,base:String):Synology? {
  val saved=vault(c).read() ?: return null
  if(saved.first!=base)return null
  val json=try{JSONObject(saved.second)}catch(_:Exception){clear(c);return null}
  val device=json.optString("d")
  val result=try{Synology(base).signIn(json.getString("u"),json.getString("p"),"",device,true)}
   catch(e:ApiFailure){if(SignInMemoryPolicy.forget(e.code)){clear(c);throw ApiFailure(SignInMemoryPolicy.reported(e.code))};throw e}
  Vault(c).save(base,result.sid)
  if(result.device.isNotBlank() && result.device!=device)save(c,base,json.getString("u"),json.getString("p"),result.device)
  return Synology(base,result.sid)
 }
}
