fun main() {
    // 5.1
    birthdayGreeting()

    // 5.2
    println(birthdayGreetingString())

    // 5.3
    println(birthdayGreetingName("Rover"))
    println(birthdayGreetingName("Rex"))

    // 5.4
    println(birthdayGreetingFull("Rover", 5))
    println(birthdayGreetingFull("Rex", 2))

    // 5.5
    println(birthdayGreetingDefault(age = 5))
    println(birthdayGreetingDefault(age = 2))

    // 5.6
    println(birthdayGreetingNamed(name = "Rex", age = 2))
    println(birthdayGreetingNamed(age = 2, name = "Rex"))
}

// 5.1
fun birthdayGreeting() {
    println("Happy Birthday, Rover!")
    println("You are now 5 years old!")
}

// 5.2
fun birthdayGreetingString(): String {
    val nameGreeting = "Happy Birthday, Rover!"
    val ageGreeting = "You are now 5 years old!"
    return "$nameGreeting\n$ageGreeting"
}

// 5.3
fun birthdayGreetingName(name: String): String {
    val nameGreeting = "Happy Birthday, $name!"
    val ageGreeting = "You are now 5 years old!"
    return "$nameGreeting\n$ageGreeting"
}

// 5.4
fun birthdayGreetingFull(name: String, age: Int): String {
    val nameGreeting = "Happy Birthday, $name!"
    val ageGreeting = "You are now $age years old!"
    return "$nameGreeting\n$ageGreeting"
}

// 5.5
fun birthdayGreetingDefault(name: String = "Rover", age: Int): String {
    return "Happy Birthday, $name! You are now $age years old!"
}

// 5.6
fun birthdayGreetingNamed(name: String, age: Int): String {
    return "Happy Birthday, $name! You are now $age years old!"
}