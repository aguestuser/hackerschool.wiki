#### Notes on Scala for the Impatient

### Questions:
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

### Docs
* Check RichInt, RichDouble, etc to figure out how to work w/ numeric types
* check StringOps for string operations

#### SYNTAX

### ASSIGNMENTS
* val assignments
  * type declarations are optional (type will be infered if not declared)
  * assignments return `Unit`
    * implication: can't chain assignments: x = y =1 would set y to 1 and x to ()

### CONDITIONALS
* if/else clasues are expressions not statements (ie: they evaluate to a value)
  * so `if (x > 0) 'a else 'b` has the value `'a` for x = 1
  * `v = if (x > 0) 1 else 2` is like  `v = x > 0 ? 1 : 2` in js

### Loops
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
  

### EXPRESSIONS
* semi-colons are optional
  * multiple expressions can be included on same line exparated by `;`'s
* implicit return
  * block contains expressions, evaluates to value of last expression

### FUNCTIONS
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

### Exceptions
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

### Arrays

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

### Maps and Tuples

* highlights:
  * Scala has a pleasant syntax for creating, querying, and traversing maps
  * You need to choose between mutable and immutable maps
  * By default, you get a hash map, but you can also get a tree map
  * You can easily convert between Scala and Java maps
  * Tuples are useful for aggregating values

#### maps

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
  
#### tuples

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

### CLASSES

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


#### constructors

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
    
### OBJECTS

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
    object TrafficLightColor extends Enumberation{
      val Red, Yellow, Green = Value
    }
    TrafficLightColor.Red // => TrafficLightColor.Value = Red
    TrafficLightColor.Red.id // => Int = 0
    TrafficLightColor.Red.toString // => String = "Red"
    ```
  * assigning Value to Enum Name for quicker access
     ```
     object TrafficLightColor extends Enumberation{
       type TrafficLightColor = Value
       val Red, Yellow, Green = Value
     }
     import TrafficLightColor._
     def doWhat(color: TrafficLightColor) =
       if (color == Red) "stop"
       ... 
     ```
      
    
