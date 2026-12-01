package org.ambienttv.home

/**
 * A NAS sign-in is a session, not a saved password, so it ends when the NAS restarts or signs the TV out.
 * Photos then stop updating while the cached set keeps showing; Home says so instead of failing silently.
 */
object PhotoSignInPolicy {
 const val EXPIRED="Session expired. Sign in again. Previous photos remain available."
 const val INCOMPLETE="Complete sign-in or MFA in settings."
 const val NOTICE="Photos not updating · sign in again"
 /** True when the last refresh was refused for want of a valid sign-in, as recorded in the saved [status]. */
 fun needed(status:String?,demo:Boolean=false)=!demo && (status==EXPIRED || status==INCOMPLETE)
 /** Text for a Home label: the [usual] wording, or the notice while a new sign-in is needed. */
 fun label(usual:String,needed:Boolean)=if(needed)NOTICE else usual
}
