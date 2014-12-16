#### Notes on Scala for the Impatient

### Questions:
* what's the difference btw/ reduce & fold?
* how to solve question 3.8 in non-imperative style w/o writing butt-ass code?
* corrollary: it seems both (1) harder to solve this problem with map/reduce pattern than a for-loop and (2) counterintuitive that it would be harder to do this in a "functional" language. what gives?
* 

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
