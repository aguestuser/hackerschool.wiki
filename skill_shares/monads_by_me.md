# My Talk on Monads

## Resources
1. [Of Algebirds...](http://www.michael-noll.com/blog/2013/12/02/twitter-algebird-monoid-monad-for-large-scala-data-analytics/#monads-in-more-detail)
2. [Old BCodr with manual parsing](https://github.com/aguestuser/supreme_clientelle/blob/fc866186c7a510a778a1eb625364d6e2c6d53614/src/main/scala/supreme_clientelle/bencode/BCodr.scala#L17-L52)
3. [New BCodr with parser combinators](https://github.com/aguestuser/supreme_clientelle/blob/fe8268460874ded4e6f507bbdaaea75c43cd4375/src/main/scala/supreme_clientelle/bencode/BCodr.scala#L27-L37)
4. [Scat Server object](https://github.com/aguestuser/scat/blob/master/src/main/scala/scat/Server.scala)
5. live code below

## Outline

1. Monads are magic!
   * exhibit A: [35 lines](https://github.com/aguestuser/supreme_clientelle/blob/fc866186c7a510a778a1eb625364d6e2c6d53614/src/main/scala/supreme_clientelle/bencode/BCodr.scala#L17-L52) to [10 lines](https://github.com/aguestuser/supreme_clientelle/blob/fe8268460874ded4e6f507bbdaaea75c43cd4375/src/main/scala/supreme_clientelle/bencode/BCodr.scala#L27-L37) w/ parser combinators!
2. Monads are algebra!
   * show [type signature](http://www.michael-noll.com/blog/2013/12/02/twitter-algebird-monoid-monad-for-large-scala-data-analytics/#monads-in-more-detail)
   * talk about `apply`(aka `unit`), `flatMap` (aka `bind`)
3. You can understand it!
   * show "among friends" diagram
   * think of `apply` as putting a thing in a box
   * think of `flatMap` as letting us take it out of the box, do something to it, and put it back in
   * but this is an oversimplification: go learn the actual albegra!
4. Demo w/ Future monad
   * emphasize where I use `apply` and `flatMap`
   * payoff: monads (like any other good thing in programming) are a useful tool for abstraction and composition
5. Back to stuff I showed at the beginning
   * (diagram)
   * show chat server code: we're composing `Future` monads
   * show `BCodr` parser combinator code: we're composing `Parser` and `ParserResult` monads
   * extra credit (if time) show source code for `Future` and `Parser` point out where they implement `apply` and `flatMap`
6. Invitation to go read more if this was interesting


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
