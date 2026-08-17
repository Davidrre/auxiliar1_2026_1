object Yapper {

  val greeting: String = "Hello"
  val farewell: String = "Goodbye"

  def main(args: Array[String]): Unit = {
    say(greeting)
    say(farewell)
  }

  def say(something:String):Unit={
    println(something)
  }
}