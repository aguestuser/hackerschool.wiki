### Day 8
12.1.14

* Goals

  * Today is JS + Scala day! (tomorrow is lisp & emacs day!)

  * Calesthenics:
    * Little Schemer for 30 min
    * 1 Nodeschool module
    * 1 Emacs rocks module

  * Project work
    * LOI
      * add tests for id match
      * look at joins library
      * add function to import DOB data
        * joins
        * insert-if
      * start doing express.js tutorials
    * FireWhisper
      * Watch Scala coursera intro
      * Ask facilitator about sources for thinking about app

  * Book work
    * FP in JS Ch 2 & 3
    * PLAI Ch 4?
      * Ask MM for help focusing?

  * Languages
    * JS
      * read about koa.js, explore yield
      * read express.js (next() as way in), folo w/ Margo
      * debugging in node
        * see browser bookmarks
        * [docs](http://nodejs.org/api/debugger.html)
        * [mocha guide](https://www.jetbrains.com/webstorm/webhelp/run-debug-configuration-mocha.html)
        * [another mocha guide](http://dailyjs.com/2013/08/22/mocha-debugger/)
        * [node debug school](https://github.com/joyent/node-debug-school)
      * nodeschools
        * bug clinic
        * async you
        * promise it won't hurt
        * stream-adventure
        * anything about yield?
      * mongo
        * read about fastjoin library

  * Papers
    * On concurrency/yield:
      * [Why coroutines won’t work on the web](http://calculist.org/blog/2011/12/14/why-coroutines-wont-work-on-the-web/)
      * [Yield: Mainstream Delimited Continuations](http://www.cs.indiana.edu/~sabry/papers/yield.pdf)
    * On functional data structures
      * [On Understanding Data Abstraction, Revisited](http://www.cs.utexas.edu/~wcook/Drafts/2009/essay.pdf) --> about trade-offs btw/ p.matrix() v. parser.matrix(p)

  * Tooling
    * install racket-mode in emacs
    * start using for little schemer
    * questions:
      * why aren't new files showing up in diredit?
      * why is 2-space tabbing breaking after linebreak?
      * git from inside emacs: worth learning?



* Guiding Questions
  * how long will it take me to learn Scala and incorporate it into project work?
  * should i really give up on PLAI?
  * what are some things I can do to nuge myself forward in emacs?


* Alan sesh

### Notes
  * FP style in LOI
    * unique ids
      * get rid of helper function for id generation
      * make mongo id a param to mock and test
    * make it modular
      * instead of p.matrix(args), try parser.matrix(p, args), with p defined statically by parser.construct (this mimics ocamel's contracts for lists, etc.)
      * see this paper on tradeoffs: http://www.cs.utexas.edu/~wcook/Drafts/2009/essay.pdf
      * functions defined outside of module won't be exported (are private)
    * _.curry to bake in args
      * use it instead of do_some_fn
      * try it on a few examples
  * firech(A)t
    * agrees w/ pivot
    * learn scala (on right track)
    * learn basic network stuff (like sockets)
    * libraries:
      * acca
      * scala Z
    * 
  * F JS
    * look at and grok alan's version of curryN
    * try _.curry on some stuff
    * koa.js
      * yield (concurrency w/o callbacks)
      * see: http://calculist.org/blog/2011/12/14/why-coroutines-wont-work-on-the-web/


* for tomorrow
  * start in on scala
  * do some FP in JS examples
  * do some emacs examples exercises
  * get emacs racket mode running, do some LS examples
  
