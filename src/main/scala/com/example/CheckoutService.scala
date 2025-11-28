package com.example

object CheckoutService {
  def calculateTotal(items: List[String]): Double = {
    val appleAmount = items.count(_ == "apple") * 0.6 / 2
    val orangeAmount = items.count(_ == "orange") * 0.25 * 2 / 3
    val amount = appleAmount + orangeAmount
    BigDecimal(amount).setScale(2, BigDecimal.RoundingMode.HALF_UP).toDouble
  }
}
