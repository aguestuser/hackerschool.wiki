# Journal 36
3.18.15

## Intentions
* crank out some homie projects for dopamine hits
* get feet back under me vis LIFE
* situate myself re: BK Shift
* get better at meeting students where they're attr
* HAVE FUN CODING!
* get on normal sleep schedule

## Goals

* Get mvp for downlow up and running. that means:
  * working server cluster
      * 1 facilitator, 20 participants
      * can send each other hello worlds
  * data flow works
    * Test mngr farms out fake requests to 20 workers
    * Workers do something fake and respond with JSON to
  * db prepped
    * Hub server has DB matching ziggy's data structure
    * Hub DB is populated with all BBL's
    * client???

* Graphs in 3 ways
* Finish Coursera Wk 3
* finish example chapter in GoF

* Estimates for Yagil
* Sort out blog
* Tim writes a test!

for later:

* binary tree mastery
  * read about [catamorphisms](http://en.wikipedia.org/wiki/Catamorphism)
  * refactor to get rid of `Leaf` (only `Empty`)
  * implement `fold`
  * grok what guillaume meant by ["suspended computation"](https://mail.google.com/mail/u/0/#inbox/14bad84fd386cb02)
  * read & understand dude's code

* refactor closest pair to hit right Big-O

* what is firebase
## Tasks

x create dev & testing db's
  * q: how is prod going to work?
x set credentials as env vars
x store credentials for db's in application.conf

x create evolution scripts (separate ones for dev & testing?)

* test read
  * use psql to insert post into posts table
  * write show/index views
  * can i see it?

* test write
  * write posts controller
  * invoke it from console to insert post
  * use psql to verify it inserted another post
  * also inspect views

* setupFakeApplication to do all of the above
  * how's that test db goin?
  * mockito/scalamock?
  * test read: setup mock w/ two posts; can i see them in view?
  * test write:
    * use controller to write, did INSERT happen?, can i see them in view?
    * use browser to write; same test

* deploy!!! (gah!)

* document

//

* config testing db
  * see [this](http://blog.originate.com/blog/2013/10/06/using-play-frameworks-in-memory-database-to-improve-test-speed/)

### Personal

* figure out backup
* do hs exit survey
* respond to maritza
* check out co-working site

### Code

* blog
  * post m/v/c
  * requires:
   * form
   * aws deploy
   x db
   x templates
   x mocking: scalaMock v. mockito
   x tests (trickiest part: mocking db)
   x [scheduling futures](http://doc.akka.io/api/akka/2.2.1/#akka.pattern.package)
   * [ec2](https://docs.aws.amazon.com/AWSEC2/latest/UserGuide/EC2_GetStarted.html)

* how to: set a future that auto-completes in 5 seconds


* update linkedin, connect to debbie


* more play tutorials!
* fuck around with a graph.mutable?
