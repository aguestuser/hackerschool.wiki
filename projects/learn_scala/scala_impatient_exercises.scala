// CH 2



//1//

//one way:

def signum(num: Int) : Int = {
  if (num < 0)
    -1
  else if (num > 0)
    1
  else
    0
}

//another way:

def signum(num: Int) = 
  if (num < 0)
    -1 else if (num > 0)
    1 else
    0

def signum(num: Int) = {
  if (num <0)
    -1
  else if (num > 0)
    1
  else
    0
}

//4//
for (i <- 10 to 0 by -1){ println(i) }

// 5 //

//with loop:

def countdown(n: Int) {
  for (n <- n to 0 by -1) { println(n) }
}

def countdown(n: Int) : Int = {
  if (n == 0){
    println(0)
    n
  }    
  else {
    println(n)
    countdown(n-1)
  }
}

// 6 //

// with loop

def unicode_prod(s: String) : Int = {
  var prod = 1
  for (i <- 0 until s.length) prod = prod * s.charAt(i).toInt 
  prod
}

// with recursion

def uni_prod(s: String) : Int = {
  if (s == "") 1
  else s.charAt(0) * uni_prod(s.tail)
}

//alt syntax:

def uni_prod(s: String) : Int =
  if (s == "")
    1 else s.charAt(0) * uni_prod(s.tail)

// 7 //

def uni_prod(s: String) : Int =
  s.foldLeft(1)((a,b) => a*b)

// 8 & 9 //

see above!

// 10 //

def to_nth(x:Int, n: Int) : Int = {
  if (n == 0) 1
  else if (n < 0)  1 / to_nth(x, -n)
  else if (n > 0 & n % 2 == 0) to_nth(x, n/2) * to_nth(x, n/2)
  else x * to_nth(x, n-1)
}

//*** CH 3 ***//

//1//

// imperative
def make_array(n: Int) : Array[Int] = {
  for (item <- new Array[Int](n)) yield Random.nextInt(n)
}

// functional
def make_array(n: Int) : Array[Int] = {
  new Array[Int](n) map { (_: Int) => Random.nextInt(n) }
}

//3//

// with loop //

def swap(arr: Array[Int]) : Array[Int] = {
  (for (i <- 0 until arr.length) yield
    if (i % 2 == 0)
      if (i == arr.size - 1) arr(i)
      else arr(i + 1)
    else arr(i - 1)
  ).toArray
}

// with map

def swap(arr: Array[Int]) : Array[Int] = {
  arr.zipWithIndex.map{ case(_, i) =>
    if (i % 2 == 0)
      if (i == arr.size - 1) arr(i)
      else arr(i + 1)
    else arr(i - 1)
  }
}

// 4 //

def sort_by_sign(a: Array[Int]) : Array[Int] = {
  a.filter(_ > 0) ++ a.filter(_ <= 0)
}

// 5 //

// FOLD for averaging

// terse (but confusing?)
def avg(a: Array[Double]) : Double = {
  (0.0 /: a)(_ + _) / a.length
}

//verbose (but less confusing?)
def avg(a: Array[Double]) : Double = {
  a.foldLeft(0.0)(_ + _) / a.length
}

// 6 //
def rev_sort(a: Array[Int]) : Array[Int] = {
  a.sortWith(_ > _)
}

// 7 //

println(Array(1,1,1,2,3).distinct.toList)
println((ArrayBuffer() ++= Array(1,1,1,1,2,3).distinct).toString)

// 8 //

// works, but seems extremely inelegant and probably slow!

def rem_tail_negs(a: Array[Int]) : Array[Int] = {
  val indices = a.zipWithIndex.filter { _._1 < 0 }.map { _._2 }.drop(1)
  a.zipWithIndex.filter { e => !indices.contains(e._2) }.map{ _._1 }
}

