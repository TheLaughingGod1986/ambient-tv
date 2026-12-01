package org.ambienttv.home
/** When a saved sign-in may be used to renew an ended NAS session, and when it must be dropped. */
object SignInMemoryPolicy {
 const val DEVICE_NAME="Ambient TV"
 /** Codes the NAS uses for a session that has ended or is not valid. */
 fun ended(code:Int)=code in listOf(106,107,119)
 /**
  * Any answer from the NAS that refuses the saved sign-in drops it, so a changed password is tried
  * once and never again. Repeated refused sign-ins can make a NAS block the TV's address.
  */
 fun forget(code:Int)=code in 400..410
 /** What the photo status reports after a refused renewal: a code that asks for MFA stays as it is. */
 fun reported(code:Int)=if(code in listOf(403,404,406))code else 119
}
