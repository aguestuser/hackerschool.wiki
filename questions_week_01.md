### Questions -- Week 1

* Racket
  * What are s-expressions *actually*? (they're filling the role of "magic words" right now in my understanding of parsing in PLAI)

* JS
  * What are sockets? How do web frameworks use them? Why is [socket.io](http://socket.io/) useful?
  * What's an interestig project to work on with Margo that would involve reading and understanding the source code for express.js?
  * How does V8 work?
    * some cool things it does: "native-code execution, just-in-time compilation, faster garbage collection, call-site caching, and in-lining"
  * how does Google's Closure compiler work?

* Languages
  * Should I learn Python?

* FP
  * What is a monad?
  * Should I work through SCIP?

* CS
  * How do stack pointers work?
  * What's the differencew between the stack and the heap?
  * What is category theory?

* Project
  * trying to be less OOP by not storing attributes in parser (translations, db, etc.), but this starts to feel unwieldy since i've got to pass these around as arguments all the time. is there another way to get the same effect (local variables in closures, etc.?)
  * how could i make my parser object a flat module instead of an object?
  * i'm told i'm using an "interpreter pattern." what does that mean?
  * also told i'm running the risk of creating an overly abstruse DSL through this pattern. are there ways i could make this code more readable?