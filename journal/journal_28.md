# Journal 28

## stuff i learned from alan

* i can pass an Int to open a socket channel
* `signedByte & 0xff` converts it to an unsigned Int
  * learned about why this is true
* wrote fold function to sum Byte Array to Int
* learned about what signed bytes are
  * in signed bytes `01111111` + `00000001` = `00000000`
  * ie:
  * something's negative is just what you would add to it to get 0
    * if i have four bits, then 0100 + 0100 = 0 (ie: 8 + 8 = 0)
      * or: 0010 + 0110 = 0 (ie: 2 + 14 = 0)
      * and: if i have a byte, then 01000000 +
  * to get something's negative, you substract the leading bit times the power that the bit's place corresponds to
  * which just yields "starting back at the bottom of the scale, plus whatever's left to go from the bottom based on the tailing bits"

^-- above could use some refreshing

* learned i could change my ByteTools methods onto methods on Byte Arrays by implementing an implicit conversion from ByteArray to RichByteArray then adding methods onto the later
  * or just implement implicits that convert from Byte Array to Int (for example) by doing a LittleEndian summation

##

* learn nio2
  * read nio primer
  * read nio2 primer
    * beeline to `AsynchronousSocketChannel`
  * read some tutorials???
  * echo server
  * chat server
  * sockets!!!

* tab categories
  * personal
  * BT-specific
  * nio
  * scala
  * grab-bag programming stuff
