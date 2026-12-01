package org.ambienttv.home
import android.accessibilityservice.AccessibilityService
import android.view.accessibility.AccessibilityEvent
import android.content.Intent

/**
 * Only reads the active window's package name, never text or child nodes.
 * It also sees remote key presses, and acts on one only: Home, while an app that keeps its player behind Home is in front.
 */
class HomeBridgeService:AccessibilityService(){
 private val handler=android.os.Handler(android.os.Looper.getMainLooper())
 private var retries=0
 private val launch=object:Runnable{override fun run(){
  val root=rootInActiveWindow
  val owner=try{root?.packageName?.toString()}finally{root?.recycle()}
  if(owner==null && retries++<4){handler.postDelayed(this,50);return}
  if(owner!="com.google.android.tvlauncher")return
  getSharedPreferences("home-bridge-state",0).edit().putLong("lastRedirectAt",System.currentTimeMillis()).apply()
  val intent=Intent(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_HOME).setClass(this@HomeBridgeService,HomeActivity::class.java).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP or Intent.FLAG_ACTIVITY_SINGLE_TOP or Intent.FLAG_ACTIVITY_RESET_TASK_IF_NEEDED)
  startActivity(intent)
 }}
 override fun onAccessibilityEvent(event:AccessibilityEvent?){
  if(event?.eventType!=AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED || event.packageName?.toString()!="com.google.android.tvlauncher")return
  // Sony opens this transparent helper while entering a dream. It is not Home;
  // redirecting it clears the previous task before the dream can reveal it.
  if(event.className?.toString()=="com.google.android.tvlauncher.BootHelperEmptyActivity") {
   handler.removeCallbacks(launch);return
  }
  handler.removeCallbacks(launch);retries=0;handler.post(launch)
 }
 private val goHome=Runnable{held=false;performGlobalAction(GLOBAL_ACTION_HOME)}
 private var held=false
 /** Every key but that one Home press is passed on untouched, and none is stored. */
 override fun onKeyEvent(event:android.view.KeyEvent?):Boolean {
  if(event?.keyCode!=android.view.KeyEvent.KEYCODE_HOME)return false
  if(event.action==android.view.KeyEvent.ACTION_UP)return held
  if(held)return true
  val root=try{rootInActiveWindow}catch(_:Exception){null}
  val front=try{root?.packageName?.toString()}finally{root?.recycle()}
  if(!AppHandover.stopsBeforeHome(front,AppPreferences.closeLeftApp(this)))return false
  // Measured on a 2015 Android TV: the player lets the decoder go about 1.3 s after Back while playing, far sooner when paused.
  val playing=try{(getSystemService(AUDIO_SERVICE) as? android.media.AudioManager)?.isMusicActive==true}catch(_:Exception){true}
  if(!performGlobalAction(GLOBAL_ACTION_BACK))return false
  // Home still happens, a moment later, whatever the app does with Back.
  held=true;handler.postDelayed(goHome,AppHandover.homeDelayMs(playing))
  getSharedPreferences("home-bridge-state",0).edit().putLong("lastStopBeforeHomeAt",System.currentTimeMillis()).apply()
  return true
 }
 override fun onInterrupt(){handler.removeCallbacks(launch)}
 override fun onDestroy(){handler.removeCallbacks(launch);if(held){handler.removeCallbacks(goHome);held=false};super.onDestroy()}
}
