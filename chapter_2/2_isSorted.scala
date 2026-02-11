object Sorted {

  def is_sorted[A](
    as: Array[A], ordered: (A, A) => Boolean
  ): Boolean = {
  /* Checks whether an Array[A] is sorted according to a given comparison
   * function */
    @annotation.tailrec
    def loop(as: Array[A]): Boolean =
      if (as.length <= 1) true
      else if (ordered(as(0), as(1))) loop(as.slice(1, as.length))
      else false
    loop(as)
  }

  def int_lower_than(a: Int, b: Int): Boolean = { a<= b }

  private def formatisSorted[A](
    as: Array[A], ordered: (A, A) => Boolean
  ): String = {
    val msg = "Is the list %s sorted according to the comparison function? %b"
    msg.format(as.mkString(","), is_sorted(as, ordered))
  }

  def main(args: Array[String]): Unit = {
    val as = Array(-1, -2, 3, 4)
    println(formatisSorted(as, int_lower_than))
  }
}
