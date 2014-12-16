### Notes on Matt Might Scala Intro
working through [Learning Scala in Small Bites](http://matt.might.net/articles/learning-scala-in-small-bites/)

### Questions
* lazy evaluation! whoa!
  * eg:
  * `scala // Lazy fields are argless functions that cache their result:
class LazyClass {
  lazy val x = { println("Evaluating x") ; 3 }
}

val lc = new LazyClass
println(lc.x)
println(lc.x)
println(lc.x)
// Prints:
// Evaluating x
// 3
// 3
// 3
