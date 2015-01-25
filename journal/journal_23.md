# Journal 23
1.13.15

## intentions for the week
* keep being social!
* help some people
* come away with solid grasp of non-blocking io in scala
  * via akka or shortest path
* maybe dive back into scala books for examples if making enough progress on supreme_clientelle?
* prototype where@t?
* don't forget javascript!
* get a stronger handle on types in Scala (spec: abstract types, etc.)


## goals
* small bit of reading (scala by example or FP in JS each day)
* bencoder, request handler, sockets (in that order?)
* where@at prototype
* lots_o_info w/ SQL?
* find a good use for combinators?

## today's tasks
* incorporate last night's learnings
  x do i want to use Bytestrings in BCodr? (A: no!)
  * write getHash: Array[Byte] / ByteString
  * write escapeHash(): String
  * write BMap.retrieve(List[BStr]) : BDecoding
  * test if i can mix in Map operations w/ BMap type

* tasks for real:
  * add Util library with:
    * byte <-> string converters
    * hash and escapeHash
    * test!
  * refactor BCodr to use Byte Arrays
    * rewrite tests
  * BDecoding accessors
    * BMap.retrieve
    * BList.retrieve?
    * BStr.toString(ba: Array[Byte]): String

x refactor BCodr
x play around with wireshark
* write BCodr#encode
/ read about how to do HTTP in scala

## clues on non-blocking io
* from Peter Fraenkel:
  * Promises/Futures and map
  * async/await
