fun main() {
    // 4.1
    val count = 2
    println("You have $count unread messages.")

    // 4.2
    val count2 = 10
    println("You have $count2 unread messages.")

    // 4.3
    val unreadCount = 5
    val readCount = 100
    println("You have ${unreadCount + readCount} total messages in your inbox.")

    // 4.4
    val numberOfPhotos = 100
    val photosDeleted = 10
    println("$numberOfPhotos photos")
    println("$photosDeleted photos deleted")
    println("${numberOfPhotos - photosDeleted} photos left")

    // 4.5
    var cartTotal = 0
    println("Total: $cartTotal")
    cartTotal = 20
    println("Total: $cartTotal")

    // 4.6
    var count3 = 10
    println("You have $count3 unread messages.")
    count3++
    println("You have $count3 unread messages.")

    // 4.7
    var count4 = 10
    println("You have $count4 unread messages.")
    count4--
    println("You have $count4 unread messages.")

    // 4.8
    val trip1 = 3.20
    val trip2 = 4.10
    val trip3 = 1.72
    val totalTripLength = trip1 + trip2 + trip3
    println("$totalTripLength miles left to destination")

    // 4.9
    val nextMeeting = "Next meeting: "
    val date = "January 1"
    val reminder = nextMeeting + date + " at work"
    println(reminder)

    // 4.10
    println("Say \"hello\"")

    // 4.11
    val notificationsEnabled: Boolean = false
    println("Are notifications enabled? " + notificationsEnabled)

    // 4.12
    var count5 = 10
    println("You have $count5 unread messages.")
    count5--
    println("You have $count5 unread messages.")
}