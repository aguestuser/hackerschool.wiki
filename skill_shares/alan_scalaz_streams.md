## Building blocks:

* Tasks
* scalaz.nio
  * off java.nio
* Proccess[Task, A]
  * (A represents a stream of A's produced by Tasks)
* ByteVector
  * part of scodec
  * https://github.com/scodec/scodec
  * http://mpilquist.github.io/blog/2013/05/27/scodec-intro/

* Exchange[ByteVector,ByteVector]
  * left is read end of pipe
  * right is write end of pipe

* can pipe read to write
  * someExchange.read.to(someExchange.write).onFailure(handleIt)
  * could have done
    * someExchange.pipe(doStuff).pipe(doOtherStuff).to(someExchange.write)

*

* what is a free monad
* what are implicit parameters



## Tasks

* task is a wrapper around a future
-> Task[A] is Future[Throwable, A]

## nio

server.accept
* takes: AsynchronousServerSocketChannel
* returns: Task[AsynchronousServerSocketChannel]
