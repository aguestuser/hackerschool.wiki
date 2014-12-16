### Day 12
12.8.14

### Goals

x respond to devin
x talk to julia about where(A)t
x ask zulip about reading express.js
x ask zulip about scala for android
x ask mary about this in mount
/
test a join translation
* finish tranlsations for pluto & 
/
* spend some time on scala
* 1 chapter in LS
* learn muliple cursors in emacs

### Questions
* memoization:
  * can't implement memoized matrix(p) because alrady cached version is syncronous but first-time version is not... ways around?
* ADT
  * similar to memoization question: if parser.build_matrix(p) changes p, it needs to return p
  * but i wanted to return a matrix!!! :)
* further abstraction:
  * seems like i could be pulling out a Collection ADT in addition to the Parser ADT.
  * what would that look like
* mutation
  * passing p recursively to collection-building functions is cool
  * but it necessitates all-but mutating p with eveyr step
  * i'm extending p and returning a new copy, but isn't that sort of cheating?
  * other ways to deal with this pattern?
* could i get more terse by using currying on get_doc (see comment on line 113)
