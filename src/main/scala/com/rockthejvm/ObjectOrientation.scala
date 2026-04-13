package com.rockthejvm

class ObjectOrientation extends App {

    //class and instance
    class Animal {

      //define fields
      val age: Int = 0

      def eat() = println("I'm eating")
    }

    val anAnimal = new Animal

    //inheritance
    class Dog(val name: String) extends Animal
      val aDog = new Dog("Shiro")

      //constructor args are not fields : need to put a val before the constructor args
      aDog.name

      //subType polymorphism
      val aDeclaredAnimal: Animal = new Dog("Hachi")
      aDeclaredAnimal.eat() // the


    //abstract class
  abstract class WalkingAnimal {
      protected val hasLegs = true // by default public, can restrict by adding protected or private
      def walk(): Unit
    }

  //"interface" = ultimate abstract type
  trait Carnivore {
    def eat(animal :Animal) : Unit
  }

  trait Philospher {
    def ?!(though: String): Unit //valid method name
  }
  //single-class inheritance, multi-trait "mixing"
  class Crocodile extends Animal with Carnivore with Philospher {
    override def eat(animal: Animal): Unit = println("I am eating you, animal!")

    override def ?!(though: String): Unit = println(s"I was thinking : $though")
  }

  val aCroc = new Crocodile
  aCroc.eat(aDog)
  aCroc eat aDog // infix notation = object method argument, only available for methods with one argument
  aCroc ?! "what is we can fly ?"

  //Operator in scala are actually method
  val basicMath = 1 + 2
  val anotherBasicMath = 1.+(2) //equalivalent

  //anonymous classes
  val dinosaur = new Carnivore {
    override def eat(animal: Animal): Unit = println("I am a dinosaur so I can eat anything")
  }

  /*
  what this means is
  class Carnivore_anonymous_23452 extends Carnivor {
      override def eat(animal: Animal): Unit = println("I am dinosaur so i can eat anythning ")
   }
   val dinosaur = new Carnivore_anonymous_23452
   */

  //Singleton Object
  object MySingleton { // the only instance of the MySingleton type
    val mySpecialValue = 53234532
    def mySpecialMethond(): Int = 5327
    def apply(x : Int): Int = x + 1
  }
  MySingleton.mySpecialMethond()
  MySingleton.apply(65)
  MySingleton(65) //equivalent to Mysingleton.apply(65)
  object Animal { //companion - companion object
    //Companions can access each other's private fields/method
    //singleton Animal and instance of Animal are different things
    val canLiveIndefinitely = false
  }
  val animalsCanLiveForever = Animal.canLiveIndefinitely // "static" field method

  /*
  case classes = lightweight data structure with some boilerplate
  -sensible equal and hashcode
  -serialization
  -companion with apply
  -pattern matching
   */
  case class Person(name: String, age: Int)
  //may be constructed without new
  val bob = Person("Bob", 54) //Person.apply("Bob", 54)

  //exceptions
  try {
    //code that can throw
    val x: String = null
    x.length
  } catch {
    case e: Exception => "some error message"
  } finally {
    //executed no matter what
  }

  //generics
  abstract class MyList[T] {
    def head: T
    def tail: MyList[T]
  }

  //Using a generic with a concrete type
  val aList: List[Int] = List(1,2,3) //List.apply(1,2,3)
  val first = aList.head // Int
  val rest = aList.tail
  val aStringList = List("hello", "Scala")
  val firstString = aStringList.head // String

  //Point #1: in scala we usually operate with IMMUTABLE value/objects
  //Any modification to an object must return ANOTHER object
  /*
    Benefits
    1. Works great in multithreading environment
    2. Helps making the sense of the code ("Reasoning about")
   */
  val reversedList = aList.reverse // returns a new list

  //Point #2: Scala is closest to OO ideal

}

