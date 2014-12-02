### Day 4
11.20.2014

#### Goals
* Pair w/ Cerek, learn some Haskel stuff
  x check
* Go to Alan's talk
  x check [[see notes|talks_01_alan_autodidact]]
* Work through Ch 1 & 2 of FP in JS
  / worked through Ch 1 and Ch 2.1 (functions as first-class things)
  x [riffed on 99 bottles example](http://github.com/aguestuser/hackerschool/functional_javascript/examples/99bottles.js) to eliminate mutation & add swapable song versions
* Write refs portion of lots_o_info, test w/ testing db
  -> Friday
* Import PLUTO into lots_o_info 
  -> Friday

#### Notes
* Cerek paring
  * Maybe and Just in Haskell are suuuuper interesting
  * Monads aren't the most confusing thing in the world
  * Learn You Haskel for Much Good would be a good place to start
  * Haskel can use comments to generate really useful self-documentation in cabal
  * Cerek knows EMacs

* Lindsay talk
  * potential future pairing on: distributed systems, scraping in Python

* FP in JS reading
  * truthy/existy/map example on p21
    * takeaway: FP (in microcosm) is about:
      * definition of an abstraction (eg: existence) in form of a function
      * definition of second order abstraction (eg: truthiness) out of other functional abstractions
      * passing these functions as paramaters to other functions (eg: mapping them) to achieve a desired result
  * optimization strategies to compensate for FP's performance hit
    * in-lining (replacing function calls with their evaluation)
    * code elision (not serving code that isn't used)
    * Google’s Closure compiler does this
      * -> how does Google's Closure compiler work?
  * higher order function can:
    * take a function as an argument
    * return a function as a result

* Chat w/ Rok
  * from Slovenia
  * quit lecturing position of 15 yr to move to SF and make startups! (made 3)
  * made app to dub educational videos into arbitrary number of otehr languages so they can be accessible in the Global South
  * is suuuper interested in distributed systems (etherium, etc.), was jazzed on loomio & shared pw idea, also learning haskel etc (b/c good at distributed systems)
  * could be fun to jam with! (although def. better than me)

* chat
  * searching for a way to select text, evaluate it directly in REPL
    * tried combo of sublime SendText package, replpad (w/ custom package.json file created by invoking npm) --> BREAKS b/c of _
      * -> hack 
  * lo-dash, lazy.js (like underscore, but faster and some other bells & whistles)

#### Talks
* Zulip Thread viewer (Chase)
  * zulip.chaselambert.com
* Distributed Consensus (Florian)
  * the "raft" algorithm
  * given a set of servers, choose the leader


 