# Journal 24
1.14.15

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

* sc
  x utility
    x create test suite for BDecoding singleton
    x write BDecoding.BStrify(String) : BStr(List[Byte])
    x write BDecoding.unmap
    x write BStr.toString OR BDecoding.strify(BStr): String
    x add polymorphic unnesting w/ monadic error-handling
* BCodr
  * add BCodr.encode
  * see if importing BDecoding is a good look?
 * TrackrTalkr
    * hashing
      * write getEscapedHash(List[Byte]) : String
        * write getHash(List[Byte]): Array[Byte]
        * write escapeHash(Array[Byte]): String
    * http
      * read about java http...
  * PeerTalkr
    * do tutorials on futures
    * async/await
    * also do promise-it-wont-hurt nodeschool workshop?
    * ask jim how he'd handle async io for bluetooth in haskell
    ...


* sql
  * watch talk!

* where@t
  * check in w/ mateo
  * hackstagram sesh
