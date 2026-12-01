package org.ambienttv.home
import org.junit.Assert.*
import org.junit.Test
import org.ambienttv.home.WatchRecencyPolicy.Seen
class WatchRecencyPolicyTest {
 @Test fun firstLookOnlyRecordsPlaces(){
  val seen=WatchRecencyPolicy.update(emptyMap(),listOf("a" to 10L,"b" to 20L),5000)
  assertEquals(mapOf("a" to Seen(10,0),"b" to Seen(20,0)),seen)
 }
 @Test fun movedPlaceIsStampedAndRanksAboveStalePublishedTime(){
  val before=mapOf("old" to Seen(10,0),"fresh" to Seen(20,0))
  val seen=WatchRecencyPolicy.update(before,listOf("old" to 10L,"fresh" to 90L),5000)
  assertEquals(Seen(10,0),seen["old"]);assertEquals(Seen(90,5000),seen["fresh"])
  // "fresh" was published with an older time than "old", yet now ranks first.
  assertTrue(WatchRecencyPolicy.rank(100,seen["fresh"])>WatchRecencyPolicy.rank(900,seen["old"]))
 }
 @Test fun newVideoAfterFirstLookIsStamped(){
  val seen=WatchRecencyPolicy.update(mapOf("a" to Seen(10,0)),listOf("a" to 10L,"b" to 1L),7000)
  assertEquals(Seen(1,7000),seen["b"])
 }
 @Test fun unchangedPlaceKeepsItsEarlierStampAndGoneVideosAreForgotten(){
  val seen=WatchRecencyPolicy.update(mapOf("a" to Seen(10,3000),"gone" to Seen(5,4000)),listOf("a" to 10L),9000)
  assertEquals(mapOf("a" to Seen(10,3000)),seen)
 }
 @Test fun publishedTimeStillWinsWhenNewer(){
  assertEquals(8000,WatchRecencyPolicy.rank(8000,Seen(1,3000)));assertEquals(8000,WatchRecencyPolicy.rank(8000,null))
 }
 @Test fun storedFormRoundTripsKeysWithSpaces(){
  val seen=mapOf("intent://x y#Intent;end" to Seen(12,34),"b" to Seen(-1,0))
  assertEquals(seen,WatchRecencyPolicy.decode(WatchRecencyPolicy.encode(seen)))
  assertTrue(WatchRecencyPolicy.decode(null).isEmpty());assertTrue(WatchRecencyPolicy.decode("junk\n1 x k").isEmpty())
 }
}
