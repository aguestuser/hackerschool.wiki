### Day 13
12.9.14

### Goals
x finish pluto parser refactor
* test a join translation
/
* 2 hr on scala
* 1 hr on LS
* learn multiple cursors in emaca
/
* pair on domain modeling in mongo w/ stan
* finish translation objects for pluto
* import DOB & PLUTO
* investigate pulling lat/lng from map pluto

### Questions (loi)
x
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
