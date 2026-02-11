object FibonnaciNumber {

  def fib(n: Int): Int = {
    @annotation.tailrec
    def loop(n: Int, prev: Int, curr: Int): Int =
      if (n == 0) prev
      else loop(n - 1, curr, prev + curr)
    loop(n, 0, 1)
  }

  private def formatFibonacci(x: Int): String = {
    val msg = "The %dth Fibonnaci number is %d."
    msg.format(x, fib(x))
  }

  def main(args: Array[String]): Unit = {
    val n = if (args.nonEmpty) args(0).toInt else 5
    println(formatFibonacci(n))
  }
}
