### Chapter 3: Variable Scope and Closure

#### Overview

* binding
  * any time value is bound to a name
  * var assign, args, this passing, property assign

* scope (can refer to)
  * value of this binding
  * context defined by this binding
  * "lifetime" of a variable
  * variable value resolution scheme (lexical bindings)
  -> book uses latter

* lexical scope
  * looks for most textually proximate assignment, uses it
  * (ie: within innermost context, then next out, so on)

* dynamic scope
  * long discussion, but invovles the fact that variable bindings are added to and popped from a stack
  * meaning:
  * most relavant: `this` is dynamically scoped
    * if a function returns its context and its context can be changed (via side effect), this can create problems!
    * `_.bind(fn, ctx)` locks a fn to its context (fixes this value)
    * `_.bindAll(obj, method1, method2, ...)` locks this values for all methods

* simulating closures
  * this section is cool!
  * return to it if ever desugaring JS for PLAI

<a name="ch_4">
### Chapter 4 Higher Order functions

* "best" abstraction
  * often overkill to pass more than one fn as arg
  * one of two can often be assumed to meet conditions that make the other unneces
  * in case of best: that best() knew how to unwrap its args, so you didn't need valFun and bestFun

* repeatedly
  * power of *using functions not values*
  * opens up to lots of options
  * for example, repeating a computation (who knows which one?) instead of a value, if it turns out you *want* a value, just pass it a computation that returns the value
  * diff btw:
    ```
    function repeat(times, VALUE) {
      return _.map(_.range(times), function() { return VALUE; });
    }
    ```
    &:
    ```
    function repeatedly(times, fn) {
      return _.map(_.range(times), fn);
    }
    ```
  * but what if you wanted to terminate repetition based on predicate not values in range? (even more plastic!)
    * try:
    ```
    function iterateUntil(fun, check, init) {
      var ret = [];
      var result = fun(init);
      while (check(result)) {
        ret.push(result);
        result = fun(result);
      }
      return ret;
    };
    ```
    * don't need to know how many times you want to call ahead of time!

* danger of mutation v. referential transparency
  * example of `uniqueString()` or any incrementing fn that closes over a private counter var
  * though possible to capture free variable in closure scope to make it private, you're still exposed to perils of mutation
  * you lose _referential transparency_ ie: the ability to replace any instance of a function w/ its value
    * why? b/c if a function mutates a private var, it's impossible to know what its value is ahead of time w/o knowing *exactly* how many times its been called
    * begs question: what's the alternative pattern?
