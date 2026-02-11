object Composing {

  def compose[A, B, C](f: B => C, g: A => B): A => C = {
    (a:A) => f(g(a))
  }

  def duplicate_int(a: Int): Int = {
    2*a
  }

  def multiply_int_by_3(a: Int): Int = {
    3*a
  }

  def main(args: Array[String]): Unit = {
    val f = compose(duplicate_int, multiply_int_by_3)
    val msg = "The composition result is %d"
    println(msg.format(f(1)))
  }

}
