### Collection of Cool Emacs Stuff!


### Commands


### Emacs in general

* commenting
  * M-; (with selection) comments line
  * M-; (without selection) creates comment at end of line

* editing
  * M-x replace-string
  * M-x replace-rexexp
  * M-x replace-rectangle

* navigation
  * C-M-n forward-list
  * C-M-p backward-list
  * C-M-f forward-sexp
  * C-M-b backward-sexp 

* formating
  * M-q wraps text
  * C-M-\ indents region
  * paren-matching

* help
  * C-h k prompts for keystroke, brings up help menu for keystroke
  * M-~ brings up textual menu (great for finding keyboard shortcuts)
  
* change mode
  * M-x <mode-name-here>

* Command line
  * M-x shell (brings up CLI)
  * to open multiple buffers, run M-x rename-shell and rename the buffer

* Misc
  * C-/ undo
  * C-x 1 closes window
  * C-x 0 (kills just this window)
  * C-x 2 (splits vertically)
  * C-x 3 (splits horizontally)
  * C-x o goes to next window
  * tab goes to next hyperlink
  * C-x b switch buffers
  * C-x C-b list buffers
  * C-x k close just this buffer (not emacs!
  * C-s / C-r search forward/backward (respectively) 
  * M-g g Go to line
  * theme options M-x customize-themes

#### Racket-specific
* run window
  * M-p / M-n toggle up and down in REPL history
  * M-r gives you history

* testing
  * C-x-~ takes you to error
  * fold tests: C-c C-f, C-c, C-u (unfold)

### Resources

* [Emacs Rocks!](http://emacsrocks.com/)
  * lots of fun tricks incl:
    * rectangle editing mode
    * multiple-cursors mode
    * lisp Paredit
* GNU Docs
  * [Emacs manual](http://www.gnu.org/software/emacs/manual/)
  * [Introduction to Programming in Emacs Lisp](http://www.gnu.org/software/emacs/manual/html_node/eintr/index.html#Top)
* Cheat Sheets:
  * [Bob Rogers (best?)](http://www.rgrjr.com/emacs/emacs_cheat.html)
  * [Stanford](https://ccrma.stanford.edu/guides/package/emacs/emacs.html)
  * [Guillaume's cheat sheet](
  * [Yale](http://zoo.cs.yale.edu/classes/cs210/help/emacs.html)


### Testing

* Greg's testing workflow
  * [see here](http://www.greghendershott.com/2014/11/racket-workflow.html)
  * (eventually) tuck tests in submodule (module+ test (require rackunit))...
  * require rackunit (has lots of great syntax)
  * config to have separate commands for running, running with tests
