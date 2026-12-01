package org.ambienttv.home
import org.junit.Assert.*
import org.junit.Test
class PhoneSignInPolicyTest {
 @Test fun codeIsSixUnambiguousCharacters(){
  val code=PhoneSignInPolicy.code(java.util.Random(1))
  assertEquals(6,code.length);assertTrue(code.all{it in "abcdefghjkmnpqrstuvwxyz23456789"})
  assertNotEquals(code,PhoneSignInPolicy.code(java.util.Random(2)))
 }
 @Test fun onlyPlainGetAndPostAreUnderstood(){
  assertEquals("GET" to "/abc234",PhoneSignInPolicy.target("GET /abc234 HTTP/1.1"))
  assertEquals("POST" to "/abc234",PhoneSignInPolicy.target("POST /abc234?x=1 HTTP/1.1"))
  for(bad in listOf("","PUT /a HTTP/1.1","GET /a","GET /a b HTTP/1.1","GET /a HTTP/2"))assertNull(bad,PhoneSignInPolicy.target(bad))
 }
 @Test fun formIsDecodedAndNeedsUsernameAndPassword(){
  val form=PhoneSignInPolicy.form("u=some+one&p=a%26b%3Dc+%C3%A9&o=+123456+&=x&bad=%ZZ")
  assertEquals(Triple("some one","a&b=c é","123456"),PhoneSignInPolicy.signIn(form))
  assertNull(PhoneSignInPolicy.signIn(PhoneSignInPolicy.form("u=me&p=")));assertNull(PhoneSignInPolicy.signIn(PhoneSignInPolicy.form("p=x")))
  assertEquals("",PhoneSignInPolicy.signIn(PhoneSignInPolicy.form("u=me&p=x"))!!.third)
 }
 @Test fun contentLengthIsReadWhateverItsCase(){
  assertEquals(42,PhoneSignInPolicy.contentLength(listOf("Host: tv","content-LENGTH: 42")));assertEquals(0,PhoneSignInPolicy.contentLength(listOf("Host: tv")))
 }
 @Test fun pagesAreCompleteAndNeverCached(){
  assertTrue(PhoneSignInPolicy.page().contains("type=\"password\""));assertTrue(PhoneSignInPolicy.page("Try again").contains("Try again"))
  val response=String(PhoneSignInPolicy.response("200 OK",PhoneSignInPolicy.result("Connected <b>")),Charsets.UTF_8)
  assertTrue(response.startsWith("HTTP/1.1 200 OK\r\n"));assertTrue(response.contains("Cache-Control: no-store"));assertTrue(response.contains("Connected &lt;b&gt;"))
 }
}
