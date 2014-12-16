### Notes on Scaloid

### General
* Use InteliJ!

### From Dr. Dobbs Tutorial
[link to tutorial](http://www.drdobbs.com/mobile/developing-android-apps-with-scala-and-s/240161584)

* sample:
```scala
override def onCreate(savedInstanceState: Bundle) {
  super.onCreate(savedInstanceState)
 
  contentView = new SFrameLayout {
    this += new SVerticalLayout {
      STextView("Enter your password").<<.wrap.>>
      SEditText().inputType(TEXT_PASSWORD)
      STextView("Repeat your password").<<.wrap.>>
      SEditText().inputType(TEXT_PASSWORD)
      SButton("Sign in")
    }.<<.fill.>>
  }
}
```

* requires
  * `org.scaloid.common._ import`
  * overriden `onCreate` method in a class that extends `SActivity`
  * prefixed classes (prefixed by `S`)
    * allow you to tersely build layout elements (text view, edit view, button)
    * provide instance of Context as implict param
      * can declare an implicit value or extend the SContext trait defining implicit value
      * ie: `SButton()` both creates button and adds it to `this` (the SFrameLayout context)
  * `<<` returns LayoutParams object belonging to the inner-most layout
  * `>>` returns value of object at end of chain
      
      
    
* uses DSL

#### Questions:
* how to `traits ... with ... with` work?
x how do `<<` and `>>` work?
* should i use [Maven?](http://www.scala-lang.org/old/node/345)
  * also see: [maven site](http://maven.apache.org/what-is-maven.html)
  * what other threads are running besides the UI thread?
  
