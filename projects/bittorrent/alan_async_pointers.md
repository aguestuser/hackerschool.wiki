Alan O'Donnell: Basically, you're doing some inherently asynchronous stuff, but your case class is essentially a function from PortNumber => Server. There's no asynchrony evident in that type signature though.

Alan O'Donnell: (deleted)

Alan O'Donnell: Well, maybe Port => Server is ok, but then accept would be a separate method with type Future[Client].

Alan O'Donnell: (deleted)

Alan O'Donnell: I would say first, forget about the case class--just work with Asynchronous(Server)SocketChannels directly for now.

Alan O'Donnell: Then have a method accept(server: AsynchronousServerSocketChannel): Future[AsynchronousSocketChannel].

Alan O'Donnell: Also, I don't think the buf stuff you're doing will work right now--I don't think you ever wait for the incoming data. (Either by blocking on a java Future, or by using a completion handler.) And given that you're going to eventually be wrapping things up in Scala Futures, you should pretty much always use CompletionHandlers that fill in a Future.

Alan O'Donnell: ^ By the way, every time I said Future above I meant a Scala Future.

Alan O'Donnell: As for that type error, I bet the issue is that you haven't fully implemented a CompletionHandler; you need the failed callback too. This is probably IntelliJ (or maybe Scala) trying to be helpful but actually being annoying.

Alan O'Donnell:
server.accept(null, new CompletionHandler[AsynchronousSocketChannel, Void] {
  def completed(client: AsynchronousSocketChannel, whatevs: Void) = ...
  def failed(e: Throwable, whatevs: Void) = ...
}
Alan O'Donnell: I would have thought you could skip the type params but Eclipse says I need them.

Alan O'Donnell: By the way, have you read this? http://docs.scala-lang.org/overviews/core/futures.html

Alan O'Donnell: You may need to use Scala Promises if you want to wrap CompletionHandler stuff in Scala Futures.

Alan O'Donnell: I put up a gist of some example code here: https://gist.github.com/happy4crazy/1901b1be0cb924898d13. Maybe don't take a look unless you want to see some answers ;) Although I haven't actually run it yet, just type-checked it.

Alan O'Donnell: Here are the method stubs/signatures from the gist if you're interested (again, may need to go read up on Promises):

def accept(server: AsynchronousServerSocketChannel): Future[AsynchronousSocketChannel] = ???
def read(sock: AsynchronousSocketChannel): Future[ByteVector] = ???

// harder!
def writeOnce(bs: ByteVector, sock: AsynchronousSocketChannel): Future[Integer] = ???
// interestingly, the type signature below isn't quite what I ended up using, due to a funkiness
// of Scala futures vs. Scalaz futures. But it would be possible, I think.
def write(bs: ByteVector, sock: AsynchronousSocketChannel): Future[Unit] = ???

// Here's the one I actually had to use :)
def write(bs: ByteVector, sock: AsynchronousSocketChannel)(implicit executor: scala.concurrent.ExecutionService): Future[Unit] = ???
You and Alan O'Donnell

Alan O'Donnell: Another challenge, this time without hints :), is to see if you can come up with an implementation for something like the Task.asyncfunction we looked at a while ago. To make the challenge extra challenging, I'm not even going to give an example; all you get is the following:

val f: Future[Int] = asyncF { cb =>
  // use the callback to either signal, hey, everything worked out,
  // we can fill in f with a real Int;
  // or shoot, we weren't able to get an Int after all, so signal failure somehow
}
Alan O'Donnell: The challenge here is a) understanding what asyncF "means", ie. why is that a sensible API to want, and b) what would the type of such a function look like?
