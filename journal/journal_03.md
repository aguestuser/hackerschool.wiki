### Day 3
11.18.2014

### Lessons about learning

* PROBLEM: got stuck for 2 hrs in calesthenics and felt stupid
  * (was trying to solve nodeschool functional-javascript workshop problem on recursion without mutation, was banging my head against the wall was afraid to ask facilitator or Zulip b/c problem was so small)
  * wound up talking about it over lunch
  * Nick: lesson to glean is not the "answer" to the problem but a different approach to your process that will allow you to find more , also: you can always put this sort of thing out over Zulip
  
  * ANSWER: FIRST PAIRING SESSION WITH CEREK (SO GENEROUS AND PRODUCTIVE)
    * Lessons: decompose problem into chained calls to one line array methods that map named functios defined elsewhere
    * Also learned: Haskell tail recursion compiles to for-loops in C because it's more performant. point being: often functional programs will contain internally concealed mutation for performance reasons, what matters is that outside the function scope there is no mutation, so there is referential transparency and logic can be easily reasoned about
    * Tidbits for further node work:
      * good node stack:
        * nginx, mongo/express, jade templates, api, react, sass
      * folks working with this stack: michael, vito, augustin, cerek
      * proposal: feel my way around the stack for a bit, then propose a hangout for making a toy node app in it
        * ideas for toy app: reddit for songs (actually streams songs), goal tracking app?