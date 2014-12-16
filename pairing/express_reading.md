### Express Reading Project

### Questions
* app.param() is powerful. (allows to specify polymorphic collection name in url route) how does it work?


#### architecture
* connect seems to do a lot of the work (all of the middleware)
  * see: [gitnhub] (https://github.com/senchalabs/connect)
  * mountpath arg in middleware fns is about routing
  * what does this mean: "The app itself is really just a function with three arguments, so it can also be handed to .createServer() in Node.js"


#### application.js

* (line 63): this.on('mount...)
  * when does this (app) get mounted?
  * where does the partent argument come from?
  * 

### Tools questions
* how can i grep directory for instances of next() in emacs?
* how can i search for fiple

### From REST API tutorial
* what are all the middleware modules one might want to install manually?
  * tutorial uses body-parser, what are others?
  * [here's what body-parser does](https://github.com/expressjs/body-parser)
  * {safe: true} in db declaration
    * it is a parameter for the write concern
    * what are write concerns?
      * [see manual](http://docs.mongodb.org/manual/core/write-concern/)
      * [stack overflow](http://stackoverflow.com/questions/4974686/mongodb-should-i-always-use-the-safe-option-on-updates)
