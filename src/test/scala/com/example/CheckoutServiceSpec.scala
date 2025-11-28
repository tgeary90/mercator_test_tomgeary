package com.example

import org.scalatest.flatspec.AnyFlatSpec
import org.scalatest.matchers.should.Matchers


class CheckoutServiceSpec extends AnyFlatSpec with Matchers {

  "CheckoutService" should "calculate total price with 1 apple" in {
    val items = List(
      "apple"
    )
    val total = CheckoutService.calculateTotal(items)
    total shouldBe 0.3
  }

  it should "calculate total price for multiple multiple apples" in {
    val items = List(
      "apple",
      "apple",
      "apple"
    )
    val total = CheckoutService.calculateTotal(items)
    total shouldBe 0.9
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
    total shouldBe 1.1
  }

  it should "calculate apple offer correctly" in {
    val items = List(
      "apple",
      "apple",
      "apple",
      "apple"
    )
    val total = CheckoutService.calculateTotal(items)
    total shouldBe 1.2
  }

  it should "calculate orange offer correctly" in {
    val items = List(
      "orange",
      "orange",
      "orange",
      "orange",
      "orange",
      "orange"
    )
    val total = CheckoutService.calculateTotal(items)
    total shouldBe 1.0
  }

  it should "calculate total price for no items as 0.0" in {
    val items = List()
    val total = CheckoutService.calculateTotal(items)
    total shouldBe 0.0
  }

  it should "calculate total price for mixed items with offers" in {
    val items = List(
      "apple",
      "orange",
      "apple",
      "orange",
      "orange",
      "apple",
      "apple",
      "orange",
      "orange"
    )
    val total = CheckoutService.calculateTotal(items)
    total shouldBe 2.03
  }
}
