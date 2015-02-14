# My Talk on Monads

## Resources
1. [Of Algebirds...](http://www.michael-noll.com/blog/2013/12/02/twitter-algebird-monoid-monad-for-large-scala-data-analytics/#monads-in-more-detail)
2. supreme_clientelle.bencode.OldBCodr
3. supreme_clientelle.bencode.BCodr
4. live code below

## Outline

1. show parser stuff!
2. show Monad signature
3. show Monad diagram
4. do Futures example
5. show chat server code
6. back to diagram
7. back to parser stuff!

```scala

import scala.concurrent.{Future,Promise,ExecutionContext}
import ExecutionContext.Implicits.global

// NAIVE APPROACH

def doLongThing = (0 /: (1 to 1000000000))(_+_)
def doShortThing: String = "that was short!"

// DEMO!

doLongThing
doShortThing

// SMART APPROACH

def smartDoLongThing: Future[Int] = Future{ doLongThing }

// EXPLAIN, SET UP CALLBACKS

def printShortThing(str: String): Unit = println(str)

def printLongThing(i: Int): Future[Unit] = {
  println(i)
  Future.successful(())
  }

// DEMO one chaining!

smartDoLongThing flatMap { i => printLongThing(i) }
printShortThing(doShortThing)

// DEMO two chainings!

smartDoLongThing flatMap { i =>
  printLongThing(i) flatMap { _ =>
    smartDoLongThing flatMap { newI =>
      printLongThing(newI) } } }
printShortThing(doShortThing)


```
