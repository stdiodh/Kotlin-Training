package step01_loop

fun main() {
    LoopSyntaxNotes.showExamples()
}

object LoopSyntaxNotes {
    fun showExamples() {
        println("for + range")
        for (number in 1..5) {
            print("$number ")
        }
        println()

        println("until")
        for (number in 0 until 5) {
            print("$number ")
        }
        println()

        println("downTo + step")
        for (number in 10 downTo 2 step 2) {
            print("$number ")
        }
        println()

        println("while")
        var value = 1
        while (value <= 3) {
            print("$value ")
            value++
        }
        println()

        println("repeat")
        repeat(3) { index ->
            println("index = $index")
        }
    }
}
