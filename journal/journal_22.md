# Journal 22
1.12.15

## WHAT ARE BYTES

* 8-bit sequence with 7 bits for values and 1 bit for sign
* :. can express integers from -128 to 128
* numbers with |abs| > 128 are evaluated... how?
* some puzzles:
  * `130.toByte => -126`
  * `254.toByte => -2`
  * `258.toByte => 2`
  * `-130.toByte => 126`
  * `-258.toByte => -2`
  * `-254.toByte => 2`




# intentions for the week
* keep being social!
* help some people
* come away with solid grasp of non-blocking io in scala
  * via akka or shortest path
* maybe dive back into scala books for examples if making enough progress on supreme_clientelle?
* prototype where@t?
* don't forget javascript!
* get a stronger handle on types in Scala (spec: abstract types, etc.)


# goals
* small bit of reading (scala by example or FP in JS each day)
* bencoder, request handler, sockets (in that order?)
* where@at prototype
* lots_o_info w/ SQL?
* find a good use for combinators?

# today's tasks
x refactor tests
x look at actor example in scala by example
* play around with wireshark
* write BCodr#encode
/ read about how to do HTTP in scala


# useful stuff:

* sockets
  * non-blocking io
  * futures promises
  * agent (piece of akk that can do non-blocking IO w/o actors)
  * java.nio

* akka can do this well
  * spray built on top of akka built on top of non-blocking io library

* play
  * can do http & sockets
