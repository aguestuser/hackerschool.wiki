# Journal 21
1.8.15

## Questions

* how the heck to I implement an ADT in Scala?
  * where do I specify the implementation of sybtypes?
  * how do I construt instances of them?
  * how do I specify extractors
* should I test for BDecoding subtype in decodeOne or decodeMany?
* should decoding lists and dictionaries happen in decodeOne or decodeMany?
* composing a list of BDecodings v. list of Atoms (Str/Ints)
  * I can cons onto list of BDecodings
  * consing onto list of atoms inside of branch of decodeOne that's decoding a list is tricky/impossible because i've got the other half of the tuple to deal with, and i'm not sure how to make it "return back up"
    * one round gives me a new tail, but nested calls are going to give me even newer tails and i'm not sure how to make them return back to the top level insteal of

## Alan pointers on BCodr


```
def toString(b : ???) : String = b match {
  case b is a string => ...
  case b is an int =>
}
```

Option an algebraic data type?
List[A]
- Empty
- NonEmpty (head : A, tail : List[A])

# What happens to the rest of the bytes?
def decodeOne(bs: Bytes): Bdecoding

i123e... --> 123

def decodeMany(bs: Bytes): List[Bdecoding]

Inty Int
Stringy String
Listy ???
Dictionary ???

if (isStringy(b)) {
                   }
else if (isInty(b)) {
                     }
Alan O'Donnell: Simplifying assumptions: pure functional style. No mutation, side effects as you gobble up a mutable stream, etc.

Alan O'Donnell: Other simplifying thing: start with writing decodeOne(bs: Bytes): ???, and then use it to build decodeMany.

Alan O'Donnell: And also think about an algebraic data type for Bdecoding.

Alan O'Donnell: The enigma: how do we reason about how far we got after we decoded something?

```









abstract class Set
case class EmptySet extends Set
case class INSSet(v: Int, rest: Set) extends Set

abstract class ISet {
  def insert(s: Set, v: Int)
  def contains(s: Set, v: Int)
  def union(s1: Set, s2: Set)
}

object Set extends ISet {
  def insert(s: Set, v: Int): Set = new INSSet (v, new EmptySet)

  def contains(s: Set, v: Int): Boolean = s match {
    case _: EmptySet => false
    case INSSet(vv, rest) => v == vv || contains(rest, v)

    ///  new cases for the new representation
  }

  def union(s1: Set, s2: Set): Set = s1 match {
    case _: EmptySet => s2
    case INSSet(vv, rest) => INSSet(vv, union(rest, s2))

    ///  new cases for the new representation

  }

}

object Main {

  Set.contains(Set.union(Set.insert(new EmptySet, 1),
               Set.insert(new EmptySet, 10)), 10) == true

}

/// --------

abstract class Set {
  def isEmpty: Boolean
  def insert(v: Int): Set
  def contains(v: Int): Boolean
  // new function!
}
class EmptySet extends Set {
  def isEmpty = true
  def insert(v: Int) = new INSSet(v, this)
  def contains(v: Int): Boolean = false
  // new function!
}
class INSSet(val v: Int, val rest: Set) extends Set {
  def isEmpty = false
  def insert(v: Int) = new INSSet(v, this)
  def contains(vv: Int): Boolean = (v == vv) || rest.contains(v)

  // new function!
}





abstract class Arithmetic {
  def eval: Int
}
case class Add(left: Arithmetic, right: Arithmetic) extends Arithmetic {
  def eval: Int = left.eval + right.eval
}
case class Sub(left: Arithmetic, right: Arithmetic) extends Arithmetic {
  def eval: Int = left.eval - right.eval
}
case class Mult(left: Arithmetic, right: Arithmetic) extends Arithmetic {
  def eval: Int = left.eval * right.eval
}
case class Div(left: Arithmetic, right: Arithmetic) extends Arithmetic {
  def eval: Int = left.eval / right.eval
}
case class Exp(left: Arithmetic, right: Arithmetic) extends Arithmetic {
  def eval: Int = left.eval ^ right.eval
}
case class Mod(left: Arithmetic, right: Arithmetic) extends Arithmetic {
  def eval: Int = left.eval % right.eval
}
case class BigS(min: Arithmetic, max: Arithmetic, body: Arithmetic) extends Arithmetic {
  def eval: Int = (for(i <- min.eval to max.eval) yield body.eval).sum
}
case class Integral(min: Int, max: Int, body: Arithmetic) extends Arithmetic {
  def eval: Int = left.eval * right.eval
}


abstract class Stream {
  def get: String
}
class FileStream extends Stream
class SocketStream extends Stream
class MemoryStream extends Stream
```
