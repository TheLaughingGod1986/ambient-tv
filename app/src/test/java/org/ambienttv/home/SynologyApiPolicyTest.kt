package org.ambienttv.home
import org.junit.Assert.*
import org.junit.Test
class SynologyApiPolicyTest {
 @Test fun advertisedCgiPathsStayInsideWebapi(){assertEquals("Foto/entry.cgi",SynologyApiPolicy.path("Foto/entry.cgi"));for(p in listOf("../entry.cgi","https://example.com/entry.cgi","/entry.cgi","entry.cgi?token=x")){try{SynologyApiPolicy.path(p);fail(p)}catch(_:IllegalArgumentException){}}}
 @Test fun signInAsksForADeviceTokenOnlyWhenStayingSignedIn(){
  val plain=SynologyApiPolicy.loginParams("u","p","","",false)
  assertEquals(setOf("account","passwd","session","format"),plain.keys)
  val first=SynologyApiPolicy.loginParams("u","p","123456","",true)
  assertEquals("123456",first["otp_code"]);assertEquals("yes",first["enable_device_token"]);assertEquals("Ambient TV",first["device_name"]);assertFalse(first.containsKey("device_id"))
  val later=SynologyApiPolicy.loginParams("u","p","","token",true)
  assertEquals("token",later["device_id"]);assertFalse(later.containsKey("otp_code"))
 }
 @Test fun advertisedVersionBoundsAreRespected(){assertEquals(7,SynologyApiPolicy.version(7,1,9));assertEquals(6,SynologyApiPolicy.version(7,1,6))}
}
