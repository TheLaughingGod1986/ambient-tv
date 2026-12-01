package org.ambienttv.home
/**
 * An app can move a video's saved place without refreshing the time it publishes for it.
 * Home therefore notes when it first sees a place move, and ranks by the later of the two times.
 */
object WatchRecencyPolicy {
 data class Seen(val position:Long,val at:Long)
 /** [rows] are key to saved place. The first look only records places; nothing is treated as new. */
 fun update(previous:Map<String,Seen>,rows:List<Pair<String,Long>>,now:Long):Map<String,Seen> {
  val next=LinkedHashMap<String,Seen>()
  for((key,position) in rows){
   if(key in next)continue
   val old=previous[key]
   next[key]=when{
    old==null->Seen(position,if(previous.isEmpty())0 else now)
    old.position!=position->Seen(position,now)
    else->old
   }
  }
  return next
 }
 fun rank(published:Long,seen:Seen?)=maxOf(published,seen?.at ?: 0)
 fun encode(seen:Map<String,Seen>)=seen.entries.joinToString("\n"){"${it.value.at} ${it.value.position} ${it.key}"}
 fun decode(text:String?):Map<String,Seen> {
  val out=LinkedHashMap<String,Seen>()
  for(line in text.orEmpty().lines()){
   val parts=line.split(" ",limit=3);if(parts.size<3)continue
   out[parts[2]]=Seen(parts[1].toLongOrNull() ?: continue,parts[0].toLongOrNull() ?: continue)
  }
  return out
 }
}
