package org.ambienttv.home
import org.junit.Assert.*
import org.junit.Test
class SignInMemoryPolicyTest {
 @Test fun onlyEndedSessionCodesRenew(){
  listOf(106,107,119).forEach{assertTrue(SignInMemoryPolicy.ended(it))}
  listOf(100,102,105,400,403,-1).forEach{assertFalse(SignInMemoryPolicy.ended(it))}
 }
 @Test fun refusedSignInIsForgottenButOtherFailuresAreNot(){
  listOf(400,401,403,404,406,407,410).forEach{assertTrue(SignInMemoryPolicy.forget(it))}
  listOf(100,119,-1,500).forEach{assertFalse(SignInMemoryPolicy.forget(it))}
 }
 @Test fun refusalIsReportedAsEndedUnlessACodeIsNeeded(){
  assertEquals(119,SignInMemoryPolicy.reported(400));assertEquals(119,SignInMemoryPolicy.reported(407))
  assertEquals(403,SignInMemoryPolicy.reported(403));assertEquals(406,SignInMemoryPolicy.reported(406))
  assertTrue(PhotoSignInPolicy.needed(PhotoSignInPolicy.EXPIRED))
 }
}
