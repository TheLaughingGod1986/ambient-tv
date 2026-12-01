package org.ambienttv.home
import org.junit.Assert.*
import org.junit.Test
class PhotoSignInPolicyTest {
 @Test fun anExpiredOrUnfinishedSignInNeedsANewOne(){
  assertTrue(PhotoSignInPolicy.needed(PhotoSignInPolicy.EXPIRED));assertTrue(PhotoSignInPolicy.needed(PhotoSignInPolicy.INCOMPLETE))
 }
 @Test fun aWorkingConnectionOrAPassingNetworkFaultDoesNot(){
  assertFalse(PhotoSignInPolicy.needed("Connected • 48 photos • Recent & memories • Personal Space"))
  assertFalse(PhotoSignInPolicy.needed("NAS timed out during thumbnail download. Try Refresh photos."))
  assertFalse(PhotoSignInPolicy.needed(null));assertFalse(PhotoSignInPolicy.needed(""))
 }
 @Test fun demoPhotosNeverAskForASignIn(){
  assertFalse(PhotoSignInPolicy.needed(PhotoSignInPolicy.EXPIRED,demo=true))
 }
 @Test fun theNoticeReplacesTheUsualWordingOnlyWhileNeeded(){
  assertEquals("Family memories",PhotoSignInPolicy.label("Family memories",false))
  assertEquals(PhotoSignInPolicy.NOTICE,PhotoSignInPolicy.label("Family memories",true))
 }
}
