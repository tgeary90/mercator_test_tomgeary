package com.example

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers


class CheckoutServiceSpec extends AnyFlatSpec with Matchers {

  "CheckoutService" should "calculate total price with 1 apple" in {
    val items = List(
      "apple"
    )
    val total = CheckoutService.calculateTotal(items)
    total shouldBe 0.6
  }

  it should "calculate total price for multiple multiple apples" in {
    val items = List(
      "apple",
      "apple",
      "apple"
    )
    val total = CheckoutService.calculateTotal(items)
    total shouldBe 1.8
  }

  it should "calculate total price for multiple apples and oranges" in {
    val items = List(
      "apple",
      "orange",
      "apple",
      "orange",
      "orange"
    )
    val total = CheckoutService.calculateTotal(items)
    total shouldBe 1.95
  }
}
