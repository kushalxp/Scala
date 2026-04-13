package com.rockthejvm

object FunctionalProgramming extends App {

  //Scala is oo
  class Person(name: String) {
    def apply(age: Int) = println(s"I have aged $age years")
  }

  val bob = new Person("Bob")
  bob.apply(43)
  bob(43) //INVOKING bob as fucntion == bob.apply(43)

  /*
  Scala run on the JVM
  Functional Programming
  -Compose fucntions
  -pass function as args
  -return furnction as results

  Conclusion: FunctionX
   */

  val simpleIncrementer = new Function1[Int, Int] {
    override def apply(arg: Int): Int = arg + 1
  }

  simpleIncrementer.apply(23)
  simpleIncrementer(23)
}
