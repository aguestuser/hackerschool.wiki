## Austin Goes to Hacker School!

### What's Hacker School?
It's a curriculum-less, facilitator-ful "un-school" full of friendly smart people who love to program all trying to help each other get better, within a loose set of anti-oppressive social rules. They do a pretty good job of describing themselves [here](http://hackerschool.com)

### What's on this Wiki?
* [Goals / Active Projects](#goals)
  * [Goals Archive](#goals_archive)
* [Questions](#questions)
  * [Questions Archive](#questions_archive)
* [Resources](#resources)
  * [Starting Rotation](#starting_rotation)
  * [Bullpen](#bullpen)
* [Interests](#interests)
* [Potential Projects](#potential_projects)
* [Things friends think I should learn](#friend_suggestions)
* [Journal](#journal)

<a name = "goals">

### Goals (Week 2)

* Have a more directed check-in (see [below](#check_in_questions))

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
    * read express.js (next() as way in)
    * folo w/ Margo

  * Tooling
    * install racket-mode in emacs
    * start using for little schemer
    * questions:
      * why aren't new files showing up in diredit?
      * why is 2-space tabbing breaking after linebreak?
      * git from inside emacs: worth learning?


* Debugger
    * Use it at least once in LOI
  * CL
    * See Geoff's slides and that person's book
    * on hold for moment (but I know the good books!)

<a name = "goals_archive">

### Goals Archive
  * [[Week 1|goals_week_01]]

<a name = "questions">

### Questions

* For check-in

* Accumulated from notes:

  * is it worth figuring out git from Emacs?
  * should I jump into the data science or algo study groups?
    * should I help create one later on?
  * what is associative data modeling?

* JS

* _What's the project for the express.js close reading?_
  * What are sockets? How do web frameworks use them? Why is [socket.io](http://socket.io/) useful?
  * How does V8 work?
    * some cool things it does: "native-code execution, just-in-time compilation, faster garbage collection, call-site caching, and in-lining"
  * how does Google's Closure compiler work?

* Languages
  * When should I learn Python?

* FP
  * What is a monad?(*actually)

* CS
  * How do stack pointers work? What's the differencew between the stack and the heap?

<a name="questions_archive">

### Questions Archive
  * [[Week 1|questions_week_01]]

<a name="resources">
### Resources

<a name="starting_rotation">
### Starting Rotation (books to work through actively)

1. [PLAI](http://mitpress.mit.edu/sicp/full-text/book/book.html)
2. [Functional Javascript](http://it-ebooks.info/book/2573/)
  * [source code](https://github.com/funjs)
  * [site](http://www.functionaljavascript.com/)

<a name = "bullpen">
### Bullpen

#### Functional Programming

* Books
  * [Functional Javascript](http://it-ebooks.info/book/2573/)
    * source code: [https://github.com/funjs](https://github.com/funjs)
  * [Little Schemer](ftp://ftp.fixme.ch/free_for_all/Ebook/IT%20eBooks/Software%20Engineering/System%20&%20Scientific/Scheme/The%20Little%20Schemer.pdf)
    * also see: [The Little Javascripter](http://www.crockford.com/javascript/little.html)
  * [Structure and Interpretation of Computer Programs](http://mitpress.mit.edu/sicp/full-text/book/book.html)

* Tutorials/Courses
  * [Write Yourself A Scheme in 48 Hours](http://en.wikibooks.org/wiki/Write_Yourself_a_Scheme_in_48_Hours)

* Examples
  * [Om](https://github.com/swannodette/om): leverages immutable state to do easy undos
  * [Sudoku in Clojure](https://gist.github.com/swannodette/3217582)
  * [The Obvious Python Parser](http://blog.nullspace.io/obvious-python-parser.html)
  * [Roll Your Own Window Manager](http://donsbot.wordpress.com/2007/05/01/roll-your-own-window-manager-part-1-defining-and-testing-a-model/)

* Libraries
  * [mori]()
  * [immutable-js](immutable-js)
  * flow(static typechecking for js)
    * [desription](https://code.prod.facebook.com/posts/1505962329687926/flow-a-new-static-type-checker-for-javascript/)
    * [source (ocaml)](https://github.com/facebook/flow)
  * 

#### JS
* Libraries/Frameworks
  * [jsx](http://facebook.github.io/react/docs/jsx-in-depth.html)
  * [react.js](http://facebook.github.io/react/)
  * [angular.js](https://angularjs.org/)
* Tools
  * [benchmarking](http://www.jsperf.com)

#### Scala
  * [Scala Puzzlers](http://www.artima.com/shop/scala_puzzlers)
  * [Functional Programming in Scala](http://it-ebooks.info/book/3099/)
  * [Functional Programming Principles in Scala (Coursera)](https://www.coursera.org/course/progfun)
  * [Programming in Scala 2nd edition](http://www.chegg.com/textbooks/programming-in-scala-2nd-edition-9780981531649-0981531644?trackid=SZgDVYy1&strackid=A7rm7abq&ii=1&om_ss=1)
  * [ ]

#### Language Design
  * [Programming Languages: Application and Interpretation](http://cs.brown.edu/courses/cs173/2012/book/)
  * [Modern Compiler Implementation in ML](http://www.amazon.com/Modern-Compiler-Implementation-Andrew-Appel/dp/0521607647)

#### CLI/bash
* Tutorials
  * [Learn Code the Hard Way: Command Line Crash Course](http://cli.learncodethehardway.org/book/)
  * [The Linux Command Line](http://linuxcommand.org/tlcl.php)
* Slides
  * [Geoff's Presentation]()
* 

#### Distributed Systems
* Articles
  * [Scalable Web Architecture and Distributed Systems](http://www.aosabook.org/en/distsys.html)

#### Git
* Tutorials
  * [Ry's Git Tutorial](http://rypress.com/tutorials/git/index.html)

#### CS Papers
* [An Axiomatic Basis for Computer Programming](http://www.cs.cmu.edu/~crary/819-f09/Hoare69.pdf)
* [Understanding and Expressing Scalable Concurrency](http://www.mpi-sws.org/~turon/turon-thesis.pdf)
  * See esp. Ch 2 on "Concurrency meets Parallelism"

### Docs
#### Racket
* [The Racket Guide (local)](file:///Applications/Racket%20v6.1/doc/guide/index.html)
* [Quick Guide (local)](file:///Applications/Racket%20v6.1/doc/quick/index.html#%28part._top%29)
* [Racket XREPL (local)](file:///Applications/Racket%20v6.1/doc/xrepl/index.html)

<a name="interests">
### Interests
* Functional Programming
* [Purely functional data structures](http://www.cs.cmu.edu/~rwh/theses/okasaki.pdf)
* Node.js
* MEAN stack
* Mapping
* D3
* Scraping (in Python? with Beautiful Soup?)
* Stats (in Julia?)
* Mesh networks
* Raspberry Pis
* Clojure
* Scala

<a name="potential_projects">
### Potential Projects 
* Follow along with *[Programming Languages: Application and Interpretation](http://cs.brown.edu/courses/cs173/2012/book/)* by desugaring and re-implementing JavaScript
* Re-implement Underscore.js?
* Real estate sraping/mapping app for affordable housing organizers ([rudimentary first steps here](https://github.com/the-learning-collective/lots_o_info))
* Similar app hosted locally on mesh network in Crown Heights (implementing [sudomesh](https://sudoroom.org/wiki/Mesh) with 5 volunteer sysadmins)

<a name="friend_suggestions">
### Things friends think I should learn about 
* Network protocols
* Machine learning
* Distributed systems (eg: [Eris](https://eris.projectdouglas.org/))
* Horizontal decision-making platforms (eg: [Loomio](https://www.loomio.org/))
* Texting apps that can be used securly and privately in mass mobilizations or other organizing contexts
* Tools that suport regional corporate power analysis focused on a specific metro area in dialogue with [LittleSis](http://littlesis.org)
* bash
* Emacs
* rsync, scp, or sftp
* email clients
* Secret sharing algorithm to solve collective authorization problem faced by social movements using social media accounts imposing heirarchical control structure through form of admin password (as diagnosed in [this bug report to Twitter](https://twittercommunity.com/t/bug-report-major-security-hole-in-twitter/24787))
* How to make a federated cooperative alternative to Uber
* [Phenclock](http://phenclock.org/)
* [Commons in a Box](http://commonsinabox.org/)
* Buddypress/multisites for bootstrapping orgs (like [agile learning center site](http://agilelearningcenters.org/activity/))
* [OSCurrency](https://github.com/oscurrency/oscurrency)
* [Sahana Eden](https://github.com/flavour/eden)
* [Ohana](https://github.com/codeforamerica/ohana-api)
* [PublicLab](https://github.com/publiclab/plots2)
* [Etherium](https://github.com/ethereum/)
* [CrisisCleanup](https://github.com/aarontitus/crisiscleanup/)
* [GeoNode](http://geonode.org/)

<a name="journal">
### Journal 
1. [[I'm going to Hacker School, huzzah!|journal_01]]
