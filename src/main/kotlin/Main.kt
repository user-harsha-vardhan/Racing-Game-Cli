import kotlin.random.Random
import kotlin.concurrent.thread

fun main() {
    println("🏁 Welcome to Kotlin CLI Racing Game! 🏁")
    println("3 cars are racing to the finish line...\n")

    val finishLine = 30
    val cars = listOf("🚗", "🏎️", "🚙")
    val positions = MutableList(cars.size) { 0 }
    var winner: String? = null

    while (winner == null) {
        Thread.sleep(300) // delay to simulate movement

        for (i in cars.indices) {
            // Random movement (0 to 2 steps forward)
            positions[i] += Random.nextInt(0, 3)

            // Print track
            val progress = "-".repeat(positions[i].coerceAtMost(finishLine))
            val track = progress.padEnd(finishLine, ' ')
            println("${cars[i]} |$track|")

            // Check if car finished
            if (positions[i] >= finishLine && winner == null) {
                winner = cars[i]
            }
        }

        println("\n")
    }

    println("🏆 Winner is $winner 🏆")
}
