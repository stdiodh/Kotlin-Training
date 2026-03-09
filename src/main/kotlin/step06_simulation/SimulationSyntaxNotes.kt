package step06_simulation

fun main() {
    SimulationSyntaxNotes.showExamples()
}

object SimulationSyntaxNotes {
    fun showExamples() {
        var x = 0
        var y = 0
        val commands = "UURDL"

        for (command in commands) {
            when (command) {
                'U' -> y++
                'D' -> y--
                'L' -> x--
                'R' -> x++
            }
        }

        println("final position = ($x, $y)")
    }
}
