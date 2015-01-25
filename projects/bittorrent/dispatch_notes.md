# Notes on Dispatch
[from this guide](http://dispatch.databinder.net/Dispatch.html)

## get started

* this in the terminal:
```
echo 'libraryDependencies +=
  "net.databinder.dispatch" %% "dispatch-core" % "0.11.2"' > build.sbt
sbt console
```

## requests

* define req by calling `url()` with url to submit request to
* submit req by calling `Http()` with `(<req>, <reponse_to_handle>, <way_to_parse_response>)`

* ie:

```
import dispatch._, Defaults._
val svc = url("http://api.hostip.info/country.php")
// => dispatch.Req = Req(<function1>,Properties(NoBody))
val country = Http(svc OK as.String)
// => dispatch.Future[String] = scala.concurrent.impl.Promise$DefaultPromise@78d82f9
```

## acting on response

* with for expression (won't fire until future completed):
```
for (c <- country) println(c)
=> prints "US"
```

* by forcing (NOT recommended! -- postpone as long as possible)
```
val c = country()
// => String = "US"
```

* evaluating will yield a promsie
```
country
//=> dispatch.Future[String] = scala.concurrent.impl.Promise$DefaultPromise@78d82f9
```

* could also call `.onComplete`, `.onSuccess`, `.onFailure` on the future
```
country.onSuccess( { case s => println(s) } )
// => prints "US"
```

* calling .print will show .toString() version of value wrapped in a future (if future completed)
  * completed:
  ```
  country.print
  // => String = Future("US")
  ```
  * not completed:
  ```
  Http(svc OK as.String).print
  // => String = Future(-incomplete-)
  ```
* #print is method on `EnrichedFuture` class Dispatch adds to native `Future`

* can transform future whether it's completed or not
  * using either for comprehension or map:
  ```
  val length = for (c <- country) yield c.length
  val len = country map { _.length }
  length.print
  // => String = Future(2)
  len.print
  // => String = Future(2)
  ```
  * ie: you can map functions over futures to produce other futures (just like collections)

* call Future#completOption
  * requires appending a `.getOrElse(<default>)`
  * ie: `val lengthNow = length.completeOption.getOrelse(-1)`

## abstraction over future info

* WU example
  * uses case class to encapsulate structured Location info
  * constructs request with nifty constructor method that takes a Location obj
  ```
  case class Location(city: String, state: String)
  def weatherSvc(loc: Location) = {
    host("api.wunderground.com") / "api" / "5a7c66db0ba0323a" /
      "conditions" / "q" / loc.state / (loc.city + ".xml")
  }
  val nyc = Location("New York", "NY")
  for (str <- Http(weatherSvc(nyc) OK as.String))  println(str)
  // => really long xml str with results
  ```
  * note: the `/` operator is a method
    * it concatenates each string as a path on the previous root and url encodes the string

* provide xml abstraction:
```
def weatherXml(loc: Location) : Future[scala.xml.Elem] =
Http(weatherSvc(loc) OK as.xml.Elem)
```
    * `Http` is now an implementation detail that callers of `weatherXml` don't need to worry about
    * callers do need to observe that they will get a Futre of an xml obj, not the object itself

* define a pretty-printer:
`def printer = new scala.xml.PrettyPrinter(90,2)`

* define a fn to extract farenheit temp field from xml:
```
def extractTemp(xml: scala.xml.Elem) : Float = {
  val seq = for {
    elem <- xml \\ "temp_f"
  } yield elem.text.toFloat
  seq.head
}
```
* put it all together!
```
def temperature(loc: Location) : Future[Float] =
  for (xml <- weatherXml(loc))
  yield extractTemp(xml)
```
* and call it:
` for (t <- temperature(nyc)) (println(t))`
`// => prints 32.0 (or whatever the temp is`

* BONUS: try it with several cities:
```
val cities = List(Location("New York", "NY"), Location("San Francisco", "CA"), Location("Los Angeles", "CA"))
val otherCities = List(Location("Syracuse", "NY"), Location("Seattle", "WA"), Location("Austin", "TX"))
//
def printTemps(locs: List[Location])
  val tmpMap = cities.zip(cities.map(temperature)).toMap
  for {
    city <- tm.keys
    tmp <- tm(city)
  } println( city.city + ", " + city.state + ": " + tmp.toString)
}
//
// printTemps(cities)
// ...prints:
// New York, NY: 33.6
// Los Angeles, CA: 68.5
// San Francisco, CA: 65.4
// ...
// printTemps(otherCities)
// ... prints:
// Syracuse, NY: 23.6
// Seattle, WA: 44.2
// Austin, TX: 54.7
```
* note: above will print in non-deterministic order (b/c println is side-effect that gets called as soon as

## working with multiple futures

* compare two futures that might return at different times

* GOOD WAY: in parrallel
```
def tempCompare(locA: Location, locB: Location) = {
  val pa = tempF(locA)
  val pb = tempF(locB)
  for {
    a <- pa
    b <- pb
  } yield a.compare(b)
```
* in parrallel because:
  * pb getting packed into b doesn't wait for pa getting packed into a, because:
    * pa & pb have known values: they are futures

* BAD WAY: in sequence (but still non-blocking)
```
def sequentialTempCompare(locA: Location, locB: Location) =
  for {
    a <- temperature(locA)
    b <- temperature(locB)
  } yield a.compare(b)
```
* not in parralel because:
  * b waits to get packed until a is packed, which it has to do because:
    * a packing is a callback, if known, b must be in future (

* ie: wrapping a thing in a future lets you talk about it without waiting in sequence???

* upshot:
  * independent futures should be defined outside for expression to execute in par
  * dependent futures should be defined in sequence inside for expression

## working with arbitrarily many futures

* generate list of futures

```
def getTemps(locs: List[Location]) : List[Future[(Float, Location)]] =
  for (loc <- locs)
    yield for (t <- tempF(loc))
      yield (t -> loc)
```

* generate future of lists

```
def getMax(temps: List[Future[(Float, Location])]) : Future[(Float,Location)] =
  for (ts <- Future.sequence(temps)) // creates Future[List[(Float,Location]]
    yield ts.maxBy{ _._1}
```

* put it together!

```
def hottest(locs: List[Location]) : Location = getMax(getTemps(locs))._2
```

## failed futures

* [see here for some examples](http://dispatch.databinder.net/A+future+of+success+and+failure.html)

* create a request that will fail
```
val str = Http(host("dkdkdksd39c.io") OK as.String)
```

* try to print it (funny result!)
```
str.print
// => Future(!http://dkdkdksd39c.io/!)
```

* try to apply it (throws error!)
```
str()
// => Java.net.ConnectException: http://dkdkdksd39c.io/...
```

* try to transform it (no dice!)
```
val len = str.map { _.length }
len.print
=> Future(!http://dkdkdksd39c.io/!)
```

* try deferred operations on it (grr!)

```
for (s <- str) println(s)
// => nothing happens
newStr.map{ println }
// => scala.concurrent.Future[Unit] = scala.concurrent.impl.Promise$DefaultPromise@3e57ec3e
```


## success is the only option

* strategy
  * translate uncertainty about sucess or failure of future into an option
  * -> future will always succeed, but will yield various values depending on success or failure

* Future#option
```
val strOp = Http(host("doesntexist.com") OK as.String).option
// returns a Future[Option[String]]
```
    * -> when future completes, will have value `None`

* tweak weatherXml thusly:
```
def weatherXml(loc: Location) =
  Http(weatherSvc(loc) OK as.xml.Elem).option
```

* now you can return a .headOption instead of a head (from seq of xml extraction results):
```
def extractTemp(xml: scala.xml.Elem) = {
  val seq = for {
    elem <- xml \\ "temp_f"
  } yield elem.text.toFloat
  seq.headOption
}
```

* rename some vars in tempF (for readability):
```
def tempF(loc: Location) =
  for (xmlOpt <- weatherXml(loc))
    yield for {
      xml <- xmlOpt
      t <- extractTemp(xml)
    } yield t
```

* and:
  * add some extra for-expressions to extract things from options
  * throw in a flatten to get rid of `None`s
  * toss in a .headOption to allow for empty seq of results
```
def hottest(locs: Location*) = {
  val temps =
    for(loc <- locs)
      yield for (tOpt <- temperature(loc))
        yield for (t <- tOpt)
          yield (t -> loc)
  for (ts <- Future.sequence(temps)) yield {
    val valid = ts.flatten
    for (_ <- valid.headOption)
      yield valid.maxBy { _._1 }
  }
}
```
* -> will return `None` if any futures fail
* BUT: won't retain any info about failure itself!!!!

## using Either

* put error in left, success in right

* here's an example:
```
def average(nums: Traversable[Int]) : Either[String,Int] = {
  if (nums.isEmpty) Left("Can't average emptiness")
  else Right(nums.sum / nums.size)
}
```

* here's a usage of the example returning a `Left` when it can't compute an average:

```
val johnny = List(85, 60, 90)
val sarah  = List(88, 65, 85)
val billy  = List.empty[Int]

for {
  j <- average(johnny).right
  s <- average(sarah).right
  b <- average(billy).right
} yield List(j, s, b).max

// =>Either[String,Int] = Left(Can't average emptiness)
```

## Either Future

* come back and add examples from here:
http://dispatch.databinder.net/Either+Future.html

```
def weatherSvc(loc: Location) = {
  host("api.wunderground.com") / "api" / "5a7c66db0ba0323a" /
    "conditions" / "q" / loc.state / (loc.city + ".xml")
}

def weatherXml(loc: Location):
  Future[Either[String, xml.Elem]] = {
  val res: Future[Either[Throwable, xml.Elem]] =
    Http(weatherSvc(loc) OK as.xml.Elem).either // <-- KEY LINE!!!
  for (exc <- res.left)
    yield "Can't connect to weather service: \n" +
      exc.getMessage
}

def extractTemp(xml: scala.xml.Elem):
  Either[String,Float] = {
  val seq = for {
    elem <- xml \\ "temp_c"
  } yield elem.text.toFloat
  seq.headOption.toRight { /// <---- KEY LINE!!!!
    "Temperature missing in service response"
  }
}

// now we can do this...

def temperature(loc: Location):
Future[Either[String,Float]] = {
  for {
    xml <- weatherXml(loc).right  // <- see!!!
    t <- Future.successful(extractTemp(xml)).right // <-- see!?
  } yield t
}

// and this...

def hottest(locs: Location*) = {
  val temps =
    for(loc <- locs)
      yield for (tEither <- temperature(loc))
        yield (loc, tEither)
  for (ts <- Future.sequence(temps)) yield {
    val valid = for ((loc, Right(t)) <- ts)
      yield (t, loc)
    val max = for (_ <- valid.headOption)
      yield valid.maxBy { _._1 }._2
    val errors = for ((loc, Left(err)) <- ts)
      yield (loc, err)
    (max, errors)
  }
}

```

## BUILDING REQUESTS (PAYOFF!!!)

* [come back to this page](http://dispatch.databinder.net/Defining+requests.html)
