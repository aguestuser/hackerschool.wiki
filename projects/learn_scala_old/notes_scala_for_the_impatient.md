## Notes on Scala for the Impatient

## Questions:
* what's the difference btw/ reduce & fold?
* how to solve question 3.8 in non-imperative style w/o writing butt-ass code?
* corrollary: it seems both (1) harder to solve this problem with map/reduce pattern than a for-loop and (2) counterintuitive that it would be harder to do this in a "functional" language. what gives?
* how is a tree map different from a hash map? why might i want to use the former?
* how can i get my recursive print count function to work when it hits the base case (currently is trying to take the tail of an empty map)
* how can i make it work with pattern matching?
* is there a way to DRY up the tuple transformation in ex. 4.9?
*


(off-topic)
* how can i implement FRP in LOI? (and should i)?

<!-- day 1 -->

## Docs
* Check RichInt, RichDouble, etc to figure out how to work w/ numeric types
* check StringOps for string operations

### SYNTAX

## ASSIGNMENTS
* val assignments
  * type declarations are optional (type will be infered if not declared)
  * assignments return `Unit`
    * implication: can't chain assignments: x = y =1 would set y to 1 and x to ()

## CONDITIONALS
* if/else clasues are expressions not statements (ie: they evaluate to a value)
  * so `if (x > 0) 'a else 'b` has the value `'a` for x = 1
  * `v = if (x > 0) 1 else 2` is like  `v = x > 0 ? 1 : 2` in js

## Loops
* for loop
  * use generator operator: `<-`
  * `for (i <- Range)`
  * `for (i <- 1 to 10)`
    * 1 to 10 inclusive
    * written formally; `1.to(10)`
  * `for (i <- 0 until arr.length)`
    * 1 to arr.length -1
  * step by 2: `(i <- 0 until (arr.size, 2))`
  * reverse order: `(i <- (0 until arr.size).reverse)`
  * w/o index: `for (elem <- arr){ doSomething(elem) }`
  * there is no (i; test i; iterate i) form


## EXPRESSIONS
* semi-colons are optional
  * multiple expressions can be included on same line exparated by `;`'s
* implicit return
  * block contains expressions, evaluates to value of last expression

## FUNCTIONS
* `val fn val` is equiv to `val.fn(val)`
* `val fn (arg, arg2)` is equiv to `val.fn(arg,arg2)`  *
* must declare type for args, return type will be inferred
  * return type *must* be specified for recursive fns
  * `_` is used as wildcard (like alpha in ML)
* for functions with more than 1 statement in body, use blocks
  * otherwise blocks not necessary
* avoid return
  * it functions like "break"
  * in anonymous functions it doesn't return val to caller, breaks out to named fn
* default params
  * specify default vals for (optional) params
  * example:
    ```scala
    def decorate(str: String, l: String="[", r: Str="]") = l + str + r
    decorate("hello") => "[hello]"
    decorate("hello", "<", ">") => "<hello>"
    decorate("hello", r = "]<<<") => "[hello]<<<"
    ```
* variable arguments (use *)
  * example:
    ```scala
    def sum(args: Int*) = { // specifies a sequence of Ints
      var result = 0
      for (arg <- args) result += arg
      result
    }
    sum(1,2,3) => Int = 6
    sum(1 to 5: _*) // says to convert Seq `1 to 5` as an arg sequence
    ```
  * same thing recursively:
    ```scala
    def sum(args: Int*) : Int =
      if (args.length == 0)
        0 else
        args.head + sum(args.tail: _*)
    ```
* procedures
  * no return value, only called for side effect)
  * arg declaration followed by braces but no `=`, return type is `()`
  * to be explicit, you can declare return type `Unit` and use an =
* lazy values
  * example:`lazy val words = io.Source.fromFile("path/to/file").mkString`
  * will only evaluate once called
  * vs: `val words` (evaluates upon definition)
  * or: `def words` (evaluates every time called)

## Exceptions
* general:
  * example: `throw new ExceptionType("exception message")`
  * will be caught by innermost exception handler that can accept exception of type being thrown
  * if none, program terminates
  * `throw` exception has type `Nothing`
  * if 1 branch of if/else branch has type `Nothing` and other has type `Double`, then the conditional expression has type `Double`
* try/catch/throw:
  ```scala
  try{
    fn(arg)
  } catch {
    case _: SomeKindOfException => handler
    case ex: SomeOtherKindOfException => otherHandler(ex)
  }
  ```
* try { ... } finally { ... }
  * finally block executed whether try block throws error or not

<!-- day 2 -->

## Arrays

* KEY POINTS
  * Use an Array if the size is fixed, an ArrayBuffer if the size can vary
  * You don't use new when you supply initial values
  * Use () to access elements
  * Use for (elem <- arr) to traverse the elements
  * Use for (elem <- arr if ...) ...yield ... to transform into a new array
  * Scala and Java Arrays are interoperable; with ArrayBuffer, use
       scala.collection.JavaConversions

* creation
  * empty array requires new, requires type spec [<type>], takes int arg for size of array
    * example: `val a = new Array[String](10)`
  * populated array can be created more tersely:
    * example: `val s = Array("Hello", "World")

* variable size arrays: ArrayBuffer
  * import scala.collection.mutable.ArrayBuffer
  * declare like this: `val b = ArrayBuffer[Int]()`
  * populate like this: ` b += 1`
  * or this: `b += (2,3,4)`
  * or this: `b ++= Array(1,2,3)`
    * `++=` allows appending any collection
  * trim like this: `b.trimEnd(2)`
  * NOTE: above methods run in constant time, below are more expensive
  * insert like this: `ArrayBuffer(1,2,3).insert(2,6) => ArrayBuffer(1,2,6,3)`
  * or this: `ArrayBuffer(1,2,3).insert(2,7,8,9) => ArrayBuffer(1,2,7,8,9,3)`
  * NOTE: adding, trimming at end are efficient, inserting at arbitrary point is not

* iterating over array
  * see LOOPS above

* transformations
  * imperative version:
    * use loop and yield to create new copy of array with transf.
    * example:
    ```
    val a = Array(1,2,3)
    val new_a = for (item <- a) yield 2 * item // => Array(2,4,6)
    ```
    * use guard expression to filter
    * example:
    `val odd_dubs = for (item <- a if (a % 2 != 0)) yield 2 * elem // => Array(2,6)`
  * functional version (filter/map)
    * `val odd_dubs = a.filter(_ % 2 == 0).map(2 * _)`
    * or: `val odd_dubs = a.filter { _ % 2 ==0 } map { 2 * _ }`

* common algorithms
  * some_array.sum
  * some_array.max/min
  * `some_array.sort_with(_ < _)` (returns copy)
  * `scala.util.Sorting.QuickSort(some_array)` (sorts in place)
  * `some_array.mkString(',')` (like join)
  * `some_array.mkString(",", "[", "]")` (bookends joined array)

## Maps and Tuples

* highlights:
  * Scala has a pleasant syntax for creating, querying, and traversing maps
  * You need to choose between mutable and immutable maps
  * By default, you get a hash map, but you can also get a tree map
  * You can easily convert between Scala and Java maps
  * Tuples are useful for aggregating values

### maps

* basic examples
  * immutable: `val scores = Map("Alice" -> 10, "Bob" -> 3, "Cindy" -> 8)`
  * or: `val long_scores = Map(("Alice", 10), ("Bob", 3), ("Cindy", 8))`
  * mutable: `val m_scores = scala.collection.mutable.Map("alice" -> 1, "bob" -> 2, "cindy" -> 10)`
  * blank mutable: `val blank = scala.collection.mutable.HashMap[String, Int]`

* lookups
  * `val bob_score = scores("Bob") // => Int = 3`
  * will throw exception if key passed in that doesn't exist in map
  * to avoid exception: `val jim_score = scores.getOrElse("Jim", 0)`

* updates (to mutable)
  * add k/v pair: `m_scores("alice") = 10`
  * add multiple: `m_scores += ("joe" -> 9, "fred" -> 3)`
  * delete: `m_scores -= "alice"`

* updates (to immutable)
  * add pairs: `val new_scores = scores + ("fred" -> 1, "joe" -> 9)`
  * remove: `val newer_scores = new_scores - "joe"`
  * uses structure sharing! :)

* iterating
  * `for ((k,v) <- map) doSomething(k,v)`
  * get keys: `scores.keySet // => Set[_]`
  * get values: `scores.values // => Iterable[_]`
  * invert: `for ((k,v) <- scores) yield (v,k) // => Map[_,_]`

* java conversion
  * java tree map as scala map example:
  ```
  import scala.collection.JavaConversions.mapAsScalaMap
  val scores: scala.collection.mutable.Map[String, Int] =
    new java.util.TreeMap[String, Int]
  ```
  * java system properties as scala map example:
  ```
  import scala.collection.JavaConversions.propertiesAsScalaMap
  val props: scala.collection.Map[String, String] = System.getProperties()
  ```
  * scala map as java map:
  ```
  import scala.collection.JavaConversions.mapAsJavaMap
  import java.awt.font.TextAttribute._ //keys for map below
  val attrs = Map(FAMILY -> "Serif", SIZE -> 12) // scala map
  val font = new java.awt.Font(attrs) // expects java map
  ```

### tuples

* example: `val t = (1, 3.14, "Fred")`
  * type of above: Tuple3[Int, Double, String]
  * accessing by index:
    * `t._2 // => 3.15`
    * NOTE: indexing starts at 1!!! (wtf)
  * accessing by pattern matching:
    * `val (1st, 2nd, 3rd) = t // 1st = 1, 2nd = 3.14, 3rd = "Fred"

* as return values
  * `"New York".partition(_.isUpper) // yields the pair ("NY", "ew ork")`

* for zipping:
  ```
  val pairs = Array("<", "-", ">").zip(Array(2, 10, 2))
  Array(("<", 2), ("-", 10), (">", 2))
  for ((s, n) <- pairs) Console.print(s * n) // prints <<---------->>
  ```

## CLASSES

* takeaways:
  * Fields in classes automatically come with getters and setters
  * You can replace a field with a custom getter/setter without changing the client of a class—that is the “uniform access principle”
  * Use the @BeanProperty annotation to generate JavaBeans getXxx/setXxx methods
  * Every class has a primary constructor that is “interwoven” with the class definition. Its parameters turn into fields of the class. The primary constructor executes all statements in the body of the class.
  * Auxiliary constructors are optional. They are called this.

* simple example:
  ```
  class Counter {
    private var value: Int = 0 // You must initialize the field
    def increment() { value += 1 } // Methods are public by default
    def current = value
  }
  val counter = new Counter
  counter.increment()
  counter.current // => Int = 1
  ```
  * style note:
    * `()` are optional
    * convention is to use them for mutators, drop them for accessors
    * can enforce this style by not including `()` in dfn of accessors

* get/set properties
  * implicitly:
    ```
    class Person{ var age: Int = 0 } // age is private, but has public getter/setters
    val fred = new Person
    fred.age // calls fred.age()
    fred.age = 1 // calls fred.age_=(21)
    ```
  * explicitly:
    ```
    class Person {
      private var privAge: Int = 0

      def age = privAge
      def age_=(newVal: Int){
        if (newVal > privAge) privAge = newVal; // (can't get younger)
      }
    }
    ```
    ```
* getter only:
  * implicity (use val):
  ```
  class Person{ val hair: String = "black" }
  ```
  * explicitly (to mutate internally):
    * see counter example above (value is private, can be mutated through `increment()` -- but not directly or arbitrarily -- and accessed through `current`)

* object-private fields
  * class-private -- acessible to other instances of class:
  ` class Person{ private var species = 'homo sapiens' }`
  * object-private -- accessible only within current instance:
  ` class Person{ private[this] var name = ''  }`
  * superclass-private -- accessible to objects of this class or enclosing class
  ` class person { private[SomeSuperClass] var name = ''}`

* JavaBeans
  * append `@` -> creates getField, setField, field_=
  * not really sure why to do this...


### constructors

* overview:
```
class Person {
  private var name : String = ""
  private var age : Int = 0
  def this(name : String) { // An auxiliary constructor
    this() // Calls primary constructor
    this.name = name
  }
  def this(name : String, age : Int) { // Another auxiliary constructor
    this(name) // Calls previous auxiliary constructor
    this.age = age
  }
}
```

* primary constructor
  * takes params after class name:
    ` class Person(val name: String, val age: Int) { ... }`
    -> automatically initializes read-only `name` & `val` fields
    -> creates getter
  * can tweak params:
    * `class Person(name: String){..}`
      -> object-private field, or no field if no method uses name
    * `class Person(private val/var name: String){...}`
      -> private field, private getter/setter (val only yields getter)
    * `class Person(val/var name: String){val/var name: String}`
      -> private field, public getter/setter (val only yields getter)
    * `class Person(@BeanProperty val/var name: String){...}`
      -> private field, public Scala and JavaBeans getters/setters (val only yields getter)

## OBJECTS

* highlights
  * Use objects for singletons and utility methods
  * A class can have a companion object with the same name
  * Objects can extend classes or traits
  * The apply method of an object is usually used for constructing new instances of the companion class
  * To avoid the main method, use an object that extends the App trait
  * You can implement enumerations by extending the Enumeration object

* singletons
  * don't take constructor params
  * obj constructed when first used, (if never used, never constructed)

* companion objects
  * used to create class ('static') methods on a class
  * example:
  ```
  class Account{
    val id = Account.newUniqueNumber()
    ...
  }
  object Account{
    private var lastNumber = 0
    private def newUniqueNumber() { lastNumber += 1; lastNumber }
  }
  ```
* objects extending class/trait
  * example -- sharing methods on an abstract class
  ```
  abstract class UndoableAction(val description: String) {
    def undo(): Unit
    def redo(): Unit
  }
  object DoNothingAction extends UndoableAction("Do nothing") {
    override def undo() {}
    override def redo() {}
  }
  // ^ provides concrete implementations of methods on abstract calls UndoableAction
  val actions = Map("open" -> DoNothingAction, "save" -> DoNothingAction, ...)
  // ^ Open and save not yet implemented
  ```

* apply method
  * objects often have an apply method that creates and returns an object of the compansion class
  * example: `Array(1,2)` (Array class uses an apply method from Array companion obj)

* applicatio objects
  * without one, every program has to have a `main` method of type `Array[String] => Unit`
  * you can replace main method by extending App
  * example:
    * instead of:
    ```
    object Hello {
      def main(args: Array[String]) {
        println("Hello, World!")
      }
    }
    ```
    * do:
    ```
    object Hello extends App {
      if (args.size > 0) // "args" accesses command line arguments
        println("Hello, " + args(0))
      else
        println("Hello, World!")
    }

    ```

* enumerations (COOL!)
  * create object that extends Enumeration class
  * assign list of values to Value
  * or assign each individually with tuple of (ID, Value)
  * if not specified, ID is one more than previously defined ID
  * example:
    ```
    object TrafficLightColor extends Enumeration{
      val Red, Yellow, Green = Value
    }
    TrafficLightColor.Red // => TrafficLightColor.Value = Red
    TrafficLightColor.Red.id // => Int = 0
    TrafficLightColor.Red.toString // => String = "Red"
    ```
  * Alternatively, pass IDs, names to the Value method:
      ```
      val Red = Value(0, "Stop")
      val Yellow = Value(10) // Name "Yellow"
      val Green = Value("Go") // ID 1
      ```
  * assigning Value to Enum Name for quicker access
     ```
     object TrafficLightColor extends Enumeration{
       type TrafficLightColor = Value
       val Red, Yellow, Green = Value
     }
     import TrafficLightColor._
     def doWhat(color: TrafficLightColor) =
       if (color == Red) "stop"
       ...
     ```
____________
## Chapter 7
____________

## Packages

* syntax
  ```scala
  package austin {
    package guest {
      class Person
    }
  }
  // accessed with austin.guest.Activist
  ```
* multiple files
  * can extend package defined in one file in another file, like:
  ```scala
  package austin{ package guest{ class Activist extends Person } }
  ```
  * can contribute to more than one package in single file

* scope
  * relative path names: all package names of parent classes are directly accessible from within children:
    * so `austin.guest.Person.Activist` could call `guest.Utils.doSomething()`
  * can lead to collisions:
    * what if i (stupidly!) defined `package austin{ scala {} }` then tried to call `scala.collections...` from within `austin.guest.Person`?

* chained package clauses
  * in `package austin.guest{ class Person }`, other members of `austin` (like the `scala` package) aren't in scope

* top of file notation
  * this:
  ```
  package com.horstmann.impatient
  package people
  class Person
  // rest of file
  ```

  * is equivalent to this:
  ```
  package com.horstmann.impatient {
    package people {
      class Person{
      // rest of file
      }
    }
  }
  ```

* package objects
  * package can contain classes, objects, traits, but not function or variable definitions
  * package objects get around this
  * define them in parent object w/ same name as package
  * ie:
  ```
  package com.horstmann.impatient
  package object people {
    val defaultName = "John Q. Public"
  }
  package people {
    class Person {
      var name = defaultName // A constant from the package }
      ...
    }
  ```

* package visibility
  * render class members visible to specific other packages w/in package heirarchy:
  ```
  package com.horstmann.impatient.people
  class Person {
    private[people] def giveRaise(rate: Double) // visible in parent package
    private[impatient] def giveDifferentRaise(rate: Double) // viisble in package enclosing parent package
  }
  ```

* imports
  * _sole_ purpose of imports is to allow shorter aliases
  * absolute paths are always useable
  * can be used anywhere (not just top of file)
  * import all: `import somePackage._`
  * import some: `import somePackage{ onlyThis, andThis }`
  * import & rename: `import somePackage{ oldName => newName }`
  * import & hide: `import somePackage{ hideMe => _, _}` (imports everything but `hideMe`

* implicit imports
  * `java.lang._`, `scala._`, and `Predef._` are all imoported by default, so you can refer to their members without needing prefixes

______________
## CHAPTER 8
______________

## INHERITANCE

### extending
  * `extends` works like you would think it would
  * `final` renders a class unextendable
    * can also be used on methods or fields

### overriding methods
  * `override` then method definition
  * can piggypack off of superclass method with:
    `override someMethod: String = super.someMethod + "extra info"`

### type checks
  * NOTE: pattern matching is BETTER!
  `obj.isInstanceOf[SomeClass] // => Bool`
      (will return true if `obj` is instance of any class that inherits from `SomeClass`)
  `obj.asInstanceOf[SomeClass] // => obj: SomeClass || null `
  `obj.getClass // => SomeClass`
  `classOf[SomeClass] // => SomeClass`
  `obj.getClass == classOf[SomeClass] // => Boolean`

### protected fields/methods
  * `protected` prefix: accessible from any subclass, but NOT from elsewhere in the package to which the class belongs

### superclass construction
  * only primary constructor of a subclass can call a superclass constructor (auxiliary constructors can't)
  * params from subclass constructor used to constructu superclass are passed to superclass constructor
  * example:
  ```
  class Employee(name: String, age: Int, val salary : Double) extends Person(name, age){
    // define some stuff...
  }
  ```
### overriding fields
  * in body:
  ```
  class Person(val name: String) {
    override def toString = getClass.getName + "[name=" + name + "]"
  }
  class SecretAgent(codename: String) extends Person(codename) {
    override val name = "secret" // Don't want to reveal name...
    override val toString = "secret" // ...or class name
  }
  ```

  * in constructor params:
  ```
  abstract class Person {
    def id: Int // Each person has an ID that is computed in some way ...
  }
  class Student(override val id: Int) extends Person
    // A student ID is simply provided in the constructor
  ```

### override field restrictions:
  * def can only override another def
  * val can only override another val or paramaterless def
  * var can only override an abstract var

### anonymouse subclasses
  * created by including block with definitions & overrides when an instance is created
  * example:

  ```
  val alien = new Person("Fred") {
     override val toString = "Greetings, Earthling! My name is Fred."
  }
  // creates new instance of anonymous subclass of Person
  ```

### abstract classes
  * class declaration prefixed by `abstract`
  * use methods that are undefined
  * concrete subclasses must define the method (need not use `override`)
  * simply omit body of method definition

### abstract fields
  * attributes that aren't defined in abstract class dfn
  * subclsses must define, can do so as params to constructor fn
  * can define abstract field using anonymous type
    * example, assume abstract `Person` class with abstract fields for `id` & `name`, then:
    ```
    val fred = new Person {
      val id = 1729
      var name = "Fred"
    }
    ```
    would provide a concrete implementation

### construction order (early dfns)
  * problem when a subclass overrides a field that gets called in a superclass constructor
  * 3 options to solve:
    * declare field as `final` (safe but not flexible)
    * declare field as `lazy` (safe but inefficient)
    * use early dfn syntax (best, but ugly)
      * example:
      ```
      class Bug extends {
        override val range = 3
      } with Creature
      ```
### class heirarchy
  * see diagram
  * value types extend `scala.AnyVal`
  * classes (like `List`) extend `scala.ScalaObject` which extends `scala.AnyRef`
  * `AnyVal` and `AnyRef` extend `Any`
  * `Null` is type whose only instance is `null`
    * `null` can be assigned to any reference but not to any value
  * `Nothing` has no instances
  * `Unit` has sole value `()`
    * not a supertype of any other type
    * but a value of any other type can be replaced with `()`

### object equality
  * `AnyRef.equals` calls `eq` which checks if references refer to same object
  * if you want a more intuitive notion of equality, use an override that checks some structural features
    * example:
    ```
    class Item(val description: String, val price: double){
      final override def equals(other: Any) = {
        val that = other.asInstanceOf[Item]
        if (that == null) false
        else description == that.description && price == that.price
      }
    }
    ```
    * note: MUST use paramater type `Any` to correctly override `AnyRef.equals`

_____________
## CHAPTER 9
_____________

## FILES & REGULAR EXPRESSIONS

### highlights

* Source.fromFile(...).getLines.toArray yields all lines of a file
* Source.fromFile(...).mkString yields the file contents as a string
* To convert a string into a number, use the toInt or toDouble method.
* Use the Java PrintWriter to write text files
* "regex".r is a Regex object
* Use """...""" if your regular expression contains backslashes or quotes
* If a regex pattern has groups, you extract their contents with the syntax for
*regex(var1, ...,varn) <- string)
* The @serializable annotation makes a Scala class serializable

## reading lines

* import file:
  ```
  import scala.io.Source
  val source = Source.fromFile("path/to/file.txt", "UTF-8")
  ```
* read as:
  * iterator:
  ` for (l <- source.getLines) doSomething(l)`
  * array:
  ` val lines = source.getLines.toArray`
  * string:
  ` val contents = source.mkString`

### read chars

* to peek with iterator:
  ```
  val iter = Source.fromFile("file.txt", "UTF-8")
  while (iter.hasNext){
    if (predicate(iter.head))
      doSomething(iter.next)
    else
      doSomethingElse
  }
  ```
### read tokens

* from file
  `val tokens = Source.fromFile(...).mkString.split('''\s+''')`
  `val nums = tokens.map(_.toDouble)`

* from console
  `val age = readInt()`, etc...

### read from URLS, etc...

`val source1 = Source.fromURL("http://horstmann.com", "UTF-8")`
`val source3 = Source.stdin`

### read from binary files

* have to use java:
  ```
  val file = new File(filename)
  val in = new FileInputStream(file)
  val bytes = new Array[Byte](file.length.toInt)
  in.read(bytes)
  in.close()
  ```
### writing text files

* have to use java
  ```
  val out = new PrintWriter("numbers.txt")
  for (i <- 1 to 100) out.println(i)
  out.close()
  ```

* with `printf`, requires call to `.format`:
  `out.print("%6d %10.2f".format(quantity, price))`

### visiting directories

* recursive method using `java.io.File`:
  ```
  import java.io.File
  def subdirs(dir: File): Iterator[File] = {
    val children = dir.listFiles.filter(_.isDirectory)
    children.toIterator ++ children.toIterator.flatMap(subdirs _)
  }
  for (d <- subdirs(dir)) doSomething(d)
  ```
  --> is there a more functional way to do this?

* file object adaptation of `java.nio.file.Files.walkFileTree`
  ```
  import java.nio.file._
  implicit def makeFileVisitor(f: (Path) => Unit) = new SimpleFileVisitor[T] {
    override def visitFile(p: Path, attrs: attribute.BasicFileAttributes) = {
      f(p)
      FileVisitResult.CONTINUE
    }
  }
  ```
### serialization

* declaration:
```
@serializable class Person {
  // define some stuff
}
```

* usage:
```
val fred = new Person(...)
import java.io._
val out = new ObjectOutputStream(new FileOutputStream("/tmp/test.obj"))
out.writeObject(fred)
out.close()
val in = new ObjectInputStream(new FileInputStream("/tmp/test.obj"))
val savedFred = in.readObject().asInstanceOf[Person]
```

### Regexes

* [docs](http://www.scala-lang.org/api/current/index.html#scala.util.matching.Regex)

* stuff:
```
val aPattern = """someRegex|someOtherRegex""".r
aPattern.findAllIn
        .findFirstIn
        .findPrefixOf
        .replaceFirstIn
        .replaceAllIn
```

### Regex Groups

* denote capturing groups with parens, use regex as extractor:
  ```
  val numitemPattern = "([0-9]+) ([a-z]+)".r
  // groups from one match:
  val numitemPattern(num, item) = "99 bottles"
  // sets num to "99", item to "bottles"
  // groups from multiple matches:
  for (numitemPattern(num, item) <- numitemPattern.findAllIn("99 bottles, 98 bottles"))
    doSomething(num, item)
  ```

________________
## CHAPTER 10
________________

## TRAITS

* class extends traits to take advantages of services in trait
* sort of like Java interfaces, but can support default implementations (unlike interface)

### highlights

* class can implement any number of traits
* traits can require that implementing classes have certain fields, methods, supercalsses
* unlike java interfaces, scala trait can provide implementations of methods & fields
* when you layer multiple traits, order madders, trat whose methods execute _first_ goes to the back

### traits as interfaces

* example:
```
trait Logger {
  def log(msg: String) // An abstract method
}
class ConsoleLogger extends Logger {
  def log(msg: String) { println(msg) }
}
```

* extending multiple traits:
`class ConsoleLogger extends Logger with Cloneable with Serializable`

* note: all Java interfaces can be used as Scala traits

### traits with concrete implementations

* Scala's idiom for mixins

* example:

```
trait ConsoleLogger {
  def log(msg: String) { println(msg) } // concrete impl. of log
}
class SavingsAccount extends Account with ConsoleLogger {
  def withdraw(amount: Double) {
    if (amount > balance) log("Insufficient funds")
      else balance -= amount
  }
someStuff
}
```

### objects with traits

* different instances can mix-in different traits
  * extend abstract trait in class declaration
  * use concrete implementation of trait when declaring instance
  * example:
  ```
  trait Logged {
    def log(msg: String) { }
  }
  trait ConsoleLogger extends Logged {
    override def log(msg: String) { println(msg) }
  }
  trait FileLogger extends Logged{
    ...
  }
  class SavingsAccount extends Account with Logged {
    def withdraw(amount: Double) {
  ￼￼￼￼if (amount > balance) log("Insufficient funds")
      else ...
    }
    ...
  }
  val acct = new SavingsAccount with ConsoleLogger
  val acct2 = new SavingsAccount with FileLogger
  ```

### layered traits

* traits can invoke each other via `super.someMethod`
* last-declared trait executes first

* example:
```
trait TimestampLogger extends Logged {
  override def log(msg: String) {
    super.log(new java.util.Date() + " " + msg)
  }
}
trait ShortLogger extends Logged {
  val maxLength = 15
  super.log(
   if (msg.length <= maxLength) msg else msg.substring(0, maxLength - 3) +"...")
  }
}
val acct1 = new SavingsAccount with ConsoleLogger with
  TimestampLogger with ShortLogger
//
// overdraw leads to:
// Sun Feb 06 17:45:45 ICT 2011 Insufficient...
// (ShorterLogger called first)
//
val acct2 = new SavingsAccount with ConsoleLogger with
 ShortLogger with TimestampLogger
//
// overdraw leads to:
// Sun Feb 06 1...
// (TimestampLogger called first)
//
```

### overriding abstract methods in traits

* if you override an abstract method from another trait without providing a concrete implementaton, you have to tag it with the `abstract` keyword
* ie: `abstract override def log`

### traits for rich interfaces

* abstract trait can define multiple concrete methods that depend on one abstract method (to be implemented later)
* example:
```
trait Logger {
   def log(msg: String)
   def info(msg: String) { log("INFO: " + msg) }
   def warn(msg: String) { log("WARN: " + msg) }
   def severe(msg: String) { log("SEVERE: " + msg) }
}
```

### concrete fields in traits

* are _not_ inherited by classes that mix them in
* fields are _added_ to the subclass when instance when it is constructed
* belong to the sublcass itself
* derrives from fact that in JVM, classes can only extend 1 superclass

### abstract fields in traits

* must be overriden/implemented in a concrete subclass

* example:
```
//note use of absract maxLength field in concrete log method
trait ShortLogger extends Logged {
  val maxLength: Int
  super.log(
  if (msg.length <= maxLength) msg else msg.substring(0, maxLength - 3) +￼"...")
}
```

### trait construction order

* is complicated! refer to book for examples! :)

* rules:
  * The superclass constructor is called first.
  * Trait constructors are executed after the superclass constructor but before the class constructor.
  * Traits are constructed left-to-right.
  * Within each trait, the parents get constructed first.
  * If multiple traits share a common parent, and that parent has already been constructed, it is not constructed again.
  * After all traits are constructed, the subclass is constructed.

### initializing trait fields

* can't pass params to trait constructor

* if you want instances to have different field values (eg: for filepaths), this cancreate a problem

* solution: declare abstract field on parent trait, then either:
  * use early definition
  * use lazy value

* early definition example:
```
trait FileLogger extends Logger {
val filename: String
  val out = new PrintStream(filename)
  def log(msg: String) { out.println(msg); out.flush() }
}
//
class SavingsAccount extends {
  val filename = "savings.log"
} with Account with FileLogger {
  ... // SavingsAccount implementation
}
```

* lazy val example:
```
trait FileLogger extends Logger {
  val filename: String
  lazy val out = new PrintStream(filename)
  def log(msg: String) { out.println(msg) } // No override needed
}
```

### traits extending classes

* traits can extend classes
* subclasses of the superclass that trait extends can mix it in
* subclsses of some other superclass cannot
* see book for details

### self types

* way to specify Type of superclass of classes trait can be mixed in with
* gaurantees classes extending other superclasses can't mixin trait
* also makes superclass methods available in trait declaration
* syntax: `this: SomeType => def someDeclaraton`
* example:
```
trait LoggedException extends Logged {
  this: Exception =>
    def log() { log(getMessage()) }
}
```
* example with duck typing (no Type, just structural specs specified):
```
trait LoggedException extends Logged {
this: { def getMessage() : String } =>
  def log() { log(getMessage()) }
}
```

____________________
## CHAPTER 10
____________________

## OPERATORS

### key points
* identifiers contain either alphanumeric or operator characters
* unary and binary operators are method calls
* operator precedence depends on the first character, associativity on the last
* the `apply` and `update` methods are called when evaluating `expr(args)`
* extrators extract tuples or sequences of values from an input

### identifiers

* names bound to variables, functions, classes, etc..
* can include unicode characters
* can be composed of operator characters
  * any ascii character besides parentheses or delimiters
  * ie: !#%&*+-/:<=>?@\^|~

### infix operators

* ie: `1 to 10`
* define by naming operator on class that goes before infix, arg to method comes after

### unary operators

* prefix and postfix operators

* postfix:
  * ex: `1 to String` (equiv to `1.toString()`

* prefix ex:
  * restricted to use by +,-,!,~
  * ex: `-a` <=> `a.unary_-`

### assignment operators

* are obvious

### precedence

* see diagram: there are rules

### associativity

* all operators are left-associative, except:
  * operators ending in colon (good example: `::`)
  * assignment operators

### apply & update methods

* lets you use function call syntax w/ objects that have an apply method (or update method)

### extractors

* an object with an `unapply` method (that destructures its arg)
* makes destructuring in pattern-matching possible
* must return an `Option` (b/c pattern matching can fail)
* usually returns an `Option[TupleN]`
* example:
```
class Fraction(num: Int, den: Int) {
  ...
}
object Fraction {
  def unapply(input: Fraction) =
    if (input.den == 0) None else Some((input.num, input.den))
}
```
* case classes always have `apply` and `unapply` methods

### extractors w/ 1 or no args

* if `unapply` extracts single value, returns `Option[ValueType]` instead of `Option[TupleN]`

* extractor can pattern match on exceptions!
* example:
```
object Number {
   def unapply(input: String): Option[Int] =
     try {
       Some(Integer.parseInt(input.trim))
     } catch {
       case ex: NumberFormatException => None
     }
}
```

* extractor can return a Boolean
* ex:
```
object IsCompound {
  def unapply(input: String) = input.contains(" ")
}
author match {
  case Name(first, last @ IsCompound()) => ...
    // Matches if the author is Peter van der Linden
  case Name(first, last) => ...
}
```
* question: what does `@` operator do in above snippet?

* unnaplySeq method
  * for extracting an arbitrary sequence of values
  * returns `Option[Seq[A]]
  * ex:
  ```
  object Name {
    def unapplySeq(input: String): Option[Seq[String]] =
      if (input.trim == "") None else Some(input.trim.split("\\s+"))
  }
  author match {
    case Name(first, last) => ...
    case Name(first, middle, last) => ...
    case Name(first, "van", "der", last) => ...
    ...
  }
  ```



_________________
## CHAPTER 12
_________________

## HIGHER ORDER FUNCTIONS

* no notes (jumped ahead and devoured it!)
* come back and take 'em!
* (also: didn't think this was necessarily the best treatment ever)

_________________
## CHAPTER 13
_________________

## COLLECTIONS

### key points
* All collections extend the Iterable trait.
* The three major categories of collections are sequences, sets, and maps.
* Scala has mutable and immutable versions of most collections.
* A Scala list is either empty, or it has a head and a tail which is again a list.
* Sets are unordered collections.
* Use a LinkedHashSet to retain the insertion order or a SortedSet to iterate in sorted order.
* + adds an element to an unordered collection; +: and :+ prepend or append to a sequence; ++ concatenates two collections; - and -- remove elements.
* The Iterable and Seq traits have dozens of useful methods for common operations. Check them out before writing tedious loops.
* Mapping, folding, and zipping are useful techniques for applying a function or operation to the elements of a collection.

### collection type heirarchy

* all collection types inherit from `Iterable` trait
  * usage: `val iter = coll.iterator; while (iter.hasNext) doStuff`
  * 3 immediate subclasses traits `Iterable`:
    * `Seq`
      * ordered sequence of values
      * ie: `List` or `Array`
      * Array is subclass `Indexed Sequence`, which allows fast random access at index
    * `Set`
      * unorderd collection of values
      * `SortedSet` elements visited always in sorted order (question: so how is it a set?)
    * `Map`
      * set of key/value pairs
      * has subclass: `SortedMap`

### mutability

* preference given to immutable collections
* default versions of `Seq`, `Set`, and `Map` are all immutable
* modification operations all create new copies

### sequences

* types of immutable sequences:
  * indexed:
    * Vector, Range
  * not indexed:
    * List, Stream, Stack, Queue

* types of mutable sequences:
  * indexed:
    * ArrayBuffer
  * non-indexed:
  * Stack, Queue, PriorityQueue, LinkedList, DoubleLInkedList

### lists

* list matches either `Nil` or `head :: tail`
* `::` is right-associative
* recursion usually used to traverse a linked list
  * ex with conditionals:
  ```
  def sum(lst: List[Int]): Int =
    if (lst == Nil) 0 else lst.head + sum(lst.tail)
  ```
  * ex with pattern matching:
  ```
  def sum(lst: List[Int]): Int = lst match {
    case Nil => 0
    case h :: t => h + sum(t)
  }
  ```
* but in this instance, we could just as easily use:
  `List.sum`

### mutable lists

* ie: `LinkedList`
* works like `List` only you can modify head and tail
  * mod head by assigning to `list.elem`
  * mod tail by assigning to `list.next`
* you _don't_ assign to `head` or `tail`

### sets

* no ordering
* implemented as hash set
  * ie: elements ordered by their `.hashCode` value
  * finding elements in hash set is _way_ faster than in array or list

* linked hash set
  * mutable
  * remembers order of insertion
  * keeps ordered list for this purpose

* sorted sets
  * immutable
  * implemented as red-black trees
  * you can iterate over them in order

* useful operations:
  * contains, subsetOf, union (`|`or `++`), intersect (`&`), diff (`&~` or `--`)

### operators for adding / removing elements

* there are a lot: see book!

* summary:
  * Append (:+) or prepend (+:) to a sequence. 2. Add (+) to an unordered collection.
  * Remove with -.
  * Use ++ and -- for bulk add and remove.
  * For lists, :: and ::: are preferred. 6. Mutations are += ++= -= --=.
  * For sets, I prefer ++ & --.
  * I stay away from ++: +=: ++=:.

### important methods for Iterable trait

* `head, last, headOption, lastOption`
* `tail, init`
* `length, isEmpty`
* `map(f), foreach(f), flatMap(f), collect(f)`
* `reduceLeft(op), reduceRigh(op), foldLeft(init)(op), foldLeft(init)(op)`
* `reduce(op), fold(init)(op), aggregate(init)(op, combineOp)`
  * like above, but in arbitrary order
* `sum, product, max, min`
  * elements must be implicitly convertible to `Numeric` trait
* `count(pred), foral(pred), exists(pred)`
* `filter(pred), filterNot(pred), partition(pred)`
  * partition returns pair of filter & filterNot
* `takeWhile(pred), dropWhile(pred), span(pred)`
  * span returns pair of takeWhile & dropWhile
* `take(n), drop(n), splitAt(n)`
  * splitAt returns pair of take & drop
* `takeRight(n), dropRight(n)`
* `slice(from, to)`
* `zip(coll2), zipAll(coll2, fill, fill2), zipWithIndex`
* `grouped(n), sliding(n)`
* `mkString(before, between, after), addString(stringBuilder, before, between, after)`
* `toIterable, toSeq, toIndexedSeq, toArray, toList, toStream, toSet, toMap`
* `copyToArray(arr), copyToArray(arr, start, lenght), copyToBuffer(buf)`

### important methods for Seq trait

### mapping

* like you would expect
* use `flatMap` if you want to flatten a map procedure that would otherwise generate a sequence of pairs (or other nested values?) into one long list (for example)


### reducing, folding, scanning, zipping

* reducing folding
  * are like i expect
  * fold/reduce w/o left or right ignore order

* scanning is cool!
  * returns a colleciton of the result of a fold at each iteration

* zipping
  * is zipping

### iterators

* sound like they should be avoided!
* lazy alternative to a collection (think cursor in mongo)
* are very fragile b/c extremely mutable (and NO referential transparency)
* sometimes useful b/c they save step of evaluating big collection in order to do some operations on it
* are a bit tedious
* can copy to another Iterable collection
* or use a stream!

### streams

* are an immutable alternative to iterators
* defn: "A stream is an immutable list in which the tail is computed lazily"
* can peak at first or first several elements of head while leaving tail unevaluated
* to view several retrieved elements, get them then force them
* values that have been retrieved are cached


* examples:

```
def numsFrom(n: BigInt): Stream[BigInt] = n #:: numsFrom(n + 1)
val tenOrMore = numsFrom(10) // => Stream(10, ?)
tenOrMore.tail.tail.tail // => Stream(13,?)
val squares = numsFrom(1).map(x => x * x) // => Stream(1, ?)
squares.take(5).force // => Stream(1,4,9,16,25)
// note no tail!
squares.force // BOOM! (infinite loop)
val words = Source.fromFile("/usr/share/dict/words").getLines.toStream words // Stream(A, ?) words(5) // Aachen
words // Stream(A, A's, AOL, AOL's, Aachen, ?)
```

### lazy views

* like streams but returns an unevaluated collection of same type that view is applied to
* also doesn't cache results
* examples:

```
val powers = (0 until 1000).view.map(pow(10, _))
powers(100)// pow(10,100) computed only now.
// other powers NOT
// calling powers(100) again will recompute (unlike stream)
//
// non-lazy:
(0 to 1000).map(pow(10, _)).map(1 / _)
// computes 2 collections w/ 1000 members
// lazy:
(0 to 1000).view.map(pow(10, _)).map(1 / _).force
// computes view that remembers both math operations
// when veiw is forced, applies both operations at once
// ie: only copmutes 1 collection w/ 1000 members
```

### interoperability w/ java collections

* is possible!
* use `import scala.collecton.JavaConversions._`
* will give you implicit conversion if you try to assign expression that evaluates to Java collection to a collection w/ explicitly declared Scala collection type
* also see `scala.collection.JavaConverters`
* see book for details

### threadsafe collections

* making mutable collections threadsafe:
* mixin one of these traits:
```
SynchronizedBuffer
SynchronizedMap
SynchronizedPriorityQueue
SynchronizedQueue
SynchronizedSet
SynchronizedStack
```

* better off to use `java.util.concurrent` tho

### parallel collections

* call `.par` on large collection to process chunks of it in parrallel
* examples:
  * `coll.par.sum`
  * `coll.par.count(_ % 2 == )`
  * `for (i <- (0 until 1000).par) print(i + " ")`
    * prints in non-sequential order
  * `for (i <- (0 until 100).par) yield i + " "`
    * sequential order preserved in return value

* collections returned by `.par` belong to types that extend following traits:
  * `ParSeq`, `Parset`, `ParMap`
  * these are NOT subtypes of `Iterable`, so you can't pass it to a function that expects any subclass of `Iterable` (ie: a normal Seq, Set, or Map)
  * can convert par coll back to a serial one with `.ser` or implement methods that take parameters of of generic types `GenIterable`, `GenSeq`, `GenSet`, `GenMap`


* folding/reducing in parallel
  * `reduce`
    * operates on parts of collection in par, then combines results
    * requires operator arg to be _associative_
  * `fold`
    * necessitates simple operations in which both args to peration are elements of list
  * `aggregate`
    * handles use cases that break `fold`
    * first argument is operation, second argument is fn for combining results of operations
    * allows for more complex operation combinations

________________
## CHAPTER 14
________________

## PATTERN MATCHING

### key points
* The match expression is a better switch, without fall-through.
* If no pattern matches, a MatchError is thrown. Use the case _ pattern to avoid that.
* A pattern can include an arbitrary condition, called a guard.
* You can match on the type of an expression; prefer this over isInstanceOf/asInstanceOf.
* You can match patterns of arrays, tuples, and case classes, and bind parts of the pattern to variables.
* In a for expression, nonmatches are silently skipped.
* A case class is a class for which the compiler automatically produces the methods that are
*eeded for pattern matching.
* The common superclass in a case class hierarchy should be sealed.
* Use the Option type for values that may or may not be present—it is safer than using null.

### better switch

* matched top-to-bottom
* no fall through!
* use case as default (else) branch
* ex:
```
val ch: Char = ...
sign = ch match {
  case '+' => 1
  case '-' => -1
  case _ => 0
}
```
* match is an expression, not a statement (ie: evaluates to a value)

### guards

* guard clause
  * can be any boolean condition
  * insert after wildcard case expression
  * ex:
  ```
  val digit: Int
  val sign: String
  val ch: ....
  ch match {
    case '+' => sign = 1
    case '-' => sign = -1
    case _ if Character.isDigit(ch) => // guard clause
      digit = Character.digit(ch, 10)
    case _ => sign = 0
  }
    ```

### variables in patterns

* if case keyword followed by var name, match expression is assigned to that var
* ex:
```
str(i) match {
  case '+' => sign = 1
  case '-' => sign = -1
  case ch => digit = Character.digit(ch, 10)
}
```
* `_` is just special case of this feature
* vars must start w/ lowercase letter
* capitalized names reserved for constants
* lowercase constants should be enclosed in backticks

### type patterns

* preferable to `.isInstanceOf`
* match on types, like:

```
obj match {
  case i: Int => i
  case s: String => Integer.parseInt(s)
  case _: BigInt => Int.MaxValue
  case _: => 0
}
```
* MUST supply variable name when matching against type
  * otherwise checks to see if the object checking *is* that object

* CAUTION: can't match on generic types w/in a map
  * ie, this won't work: `case m: Map[String, Int]`
  * but this will: `case m: Map[_, _]`
  * array types not erases, so `case a: Array[Int]` will work

### matching arrays, lists, tuples

* array ex:
```
arr match {
  case Array(0) => "0"
  case Array(x, y) => x + " " + y
  case Array(0, _*) => "0 ..."
  case _ => "something else"
}
```

* list ex:
```
lst match {
  case 0 :: Nil => "0"
  case x :: y :: Nil => x + " " + y
  case 0 :: tail => "0 ..."
  case _ => "something else"
}
```
* tuple ex:
```
pair match {
  case (0, _) => "0 ..."
  case (y, 0) => y + " 0"
  case _ => "neither is 0"
}
```

### extractors

* with pre-defined unapplySeq
```
arr match {
  case Array(0, x) => ...
  ...
}
// first el in arr matched against 0, second stored as x
```

* with regex w/ groups
```
val pattern = "([0-9]+) ([a-z]+)".r
"99 bottles" match {
  case pattern(num, item) => ...
  // Sets num to "99", item to "bottles"
}
```

### patterns in variable declarations

* pattern matching & extraction can be used in var declaration
* examples:
```
val(x,y) = (1,2) // <=> x = 1;  y = 2
val(q,r) = BigInt(10) /% 3 // => q = 3, r = 1
val Array(first, second, _*) = arr // <=> first = arr(0), second = arr(1)
```

### patterns in for expressions

* exs:
```
import scala.collection.JavaConversions.propertiesAsScalaMap
for ((k, v) <- System.getProperties()) println(k + " -> " + v)
for ((k, "") <- System.getProperties()) println(k)
for ((k, v) <- System.getProperties() if v == "") println(k)
// last 2 examples will only print keys w/ empty values
```

### case classes
* special kind of class optimized for pattern matching
* extend a normal class with classes and singleton objects
* for free:
  * constructor params become vals
  * `apply` and `unapply` methods provided
  * methods `toString, equals, hashCode, copy` provided

* example:
```
// declaration:
abstract class Amount
case class Dollar(value: Double) extends Amount
case class Currency(value: Double, unit: String) extends Amount
case object Nothing extends Amount
// usage:
amt match {
  case Dollar(v) => "$" + v
  case Currency(_, u) => "Oh noes, I got " + u
  case Nothing => ""
}
```
