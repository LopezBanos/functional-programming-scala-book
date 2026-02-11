object unCurrying {

  def curry[A, B, C](f: (A, B) => C): A => (B => C) = {
    (a: A) => (b: B) => f(a, b)
  }

  def uncurry[A, B, C](f: A => B => C): (A, B) => C = {
    (a: A, b: B) => {f(a)(b)}
  }

  def add_ints(a: Int, b: Int): Int = {
    a + b
  }

  def main(args: Array[String]): Unit = {
    val g = curry(add_ints)
    val f = uncurry(g)
    val msg = "The addition is %d"
    println(msg.format(f(4, 3)))
  }
}
