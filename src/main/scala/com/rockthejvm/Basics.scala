package com.rockthejvm

object Basics extends App {
  //Defining a value
  val meaningOfLife: Int = 42

  //Int, Boolean, Float, Char, Double, String
  val aboolean = false // tupe is optional

  //string and string operation
  val aString = "I love scala"
  val aComposedString = "I" + " " + "love" + " " + "Scala"
  val anInterpolatedString = s"The meaning of life is $meaningOfLife"

  //expression = structes that can be reduced to value
  val anExpression = 2 + 3

  //if Expression
  val ifExpression = if (meaningOfLife > 43) 56 else 999 // in java  meaning of life > 43 ? 56 : 999

  val chainedIfExpression =
    if(meaningOfLife > 43) 56
    else if(meaningOfLife < 0) -2
    else if(meaningOfLife > 999) 78
    else 0

      // code block
  val aCodeBlock = {
    //definitions
    val aLocalValue = 67

    //value of block is the value of the last expression
    aLocalValue + 3
  }

  //define a function
  def myFunction(x: Int, y : String): String =  {
    y + " " + x
  }

  //recursive function
  def factorial(n: Int): Int = {
     if(n <=1) 1
     else n * factorial(n-1)
  }

  //In scala we dont use  no loops or iteration, we use RECURSION !

  //The unit type = no meaningful value == "void" in other language
  //Type of SIDE EFFECTS
  //Type of SIDE EFFECTS
  println("I love Scala") //System.out.println, printf, print, console.log

  def myUnitReturningFunction(): Unit = {
    println("I don't love returning unit")
  }

  val theUnit = ()

}
