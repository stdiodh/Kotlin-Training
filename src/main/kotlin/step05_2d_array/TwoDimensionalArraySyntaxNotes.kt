package step05_2d_array

fun main() {
    TwoDimensionalArraySyntaxNotes.showExamples()
}

object TwoDimensionalArraySyntaxNotes {
    fun showExamples() {
        val grid = arrayOf(
            intArrayOf(1, 2, 3),
            intArrayOf(4, 5, 6)
        )

        for (row in grid.indices) {
            for (column in grid[row].indices) {
                print("${grid[row][column]} ")
            }
            println()
        }
    }
}
