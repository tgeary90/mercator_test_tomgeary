package com.example

object CheckoutService {
  def calculateTotal(items: List[String]): Double = {
    val amount = items.foldLeft(0.0)((acc, x) => if (x == "apple") acc + 0.6
                                    else if (x == "orange") acc + 0.25
                                    else acc)
    BigDecimal(amount).setScale(2, BigDecimal.RoundingMode.HALF_UP).toDouble
  }
}
