package step05_2d_array

fun main() {
    val grid = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6)
    )

    println(sumAllAnswer(grid))
    println(rowSumsAnswer(grid).contentToString())
    println(columnSumsAnswer(grid).contentToString())
    println(maxInGridAnswer(grid))
}

fun sumAllAnswer(grid: Array<IntArray>): Int {
    var sum = 0

    for (row in grid.indices) {
        for (column in grid[row].indices) {
            sum += grid[row][column]
        }
    }

    return sum
}

fun rowSumsAnswer(grid: Array<IntArray>): IntArray {
    val result = IntArray(grid.size)

    for (row in grid.indices) {
        var sum = 0
        for (column in grid[row].indices) {
            sum += grid[row][column]
        }
        result[row] = sum
    }

    return result
}

fun columnSumsAnswer(grid: Array<IntArray>): IntArray {
    val columnCount = grid[0].size
    val result = IntArray(columnCount)

    for (column in 0 until columnCount) {
        var sum = 0
        for (row in grid.indices) {
            sum += grid[row][column]
        }
        result[column] = sum
    }

    return result
}

fun maxInGridAnswer(grid: Array<IntArray>): Int {
    var max = grid[0][0]

    for (row in grid.indices) {
        for (column in grid[row].indices) {
            if (grid[row][column] > max) {
                max = grid[row][column]
            }
        }
    }

    return max
}
