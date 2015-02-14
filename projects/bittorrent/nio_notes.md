# Learning NIO

## from ibm nio primer
[link](http://www.ibm.com/developerworks/java/tutorials/j-nio/j-nio.html)

### io basics

* basic flow
  * convert stream to channel (2-directional), put blocks of bytes into a buffer, (flip), do stuff with them
  * eg:

```java
// WRITE example
// create out stream
FileOutputStream fout = new FileOutputStream( "writesomebytes.txt" );
// get an out channel
FileChannel fc = fout.getChannel();
// put pre-existing message into buffer
ByteBuffer buffer = ByteBuffer.allocate( 1024 );
for (int i=0; i<message.length; ++i) {
  buffer.put( message[i] );
}
// write buffer to channel
buffer.flip();
fc.write(buffer);
```
* note `flip()` call between read-ish operations and write op

* copy from an input channel to an output channel:
```
while (true) {
     buffer.clear();
     int r = fcin.read( buffer );

     if (r==-1) {
       break;
     }

     buffer.flip();
     fcout.write( buffer );
}
```

### async io



## ibm nio2 primer
[link](http://www.ibm.com/developerworks/library/j-nio2-1/)
