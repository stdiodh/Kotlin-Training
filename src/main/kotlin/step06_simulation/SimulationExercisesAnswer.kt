package step06_simulation

fun main() {
    println(moveOnLineAnswer("RRLRL"))
    println(finalPositionAnswer("UURDDL"))
    println(countValidMovesInBoardAnswer("RRUULLDD", 3, 3))
    println(collectCoinsAnswer(arrayOf(charArrayOf('C', '.', 'C'), charArrayOf('.', 'C', '.')), "RRD"))
}

fun moveOnLineAnswer(commands: String): Int {
    var position = 0

    for (command in commands) {
        when (command) {
            'L' -> position--
            'R' -> position++
        }
    }

    return position
}

fun finalPositionAnswer(commands: String): Pair<Int, Int> {
    var x = 0
    var y = 0

    for (command in commands) {
        when (command) {
            'U' -> y++
            'D' -> y--
            'L' -> x--
            'R' -> x++
        }
    }

    return Pair(x, y)
}

fun countValidMovesInBoardAnswer(commands: String, width: Int, height: Int): Int {
    var x = 0
    var y = 0
    var validMoveCount = 0

    for (command in commands) {
        var nextX = x
        var nextY = y

        when (command) {
            'U' -> nextY++
            'D' -> nextY--
            'L' -> nextX--
            'R' -> nextX++
        }

        if (nextX in 0 until width && nextY in 0 until height) {
            x = nextX
            y = nextY
            validMoveCount++
        }
    }

    return validMoveCount
}

fun collectCoinsAnswer(board: Array<CharArray>, commands: String): Int {
    var x = 0
    var y = 0
    var coinCount = 0

    if (board[y][x] == 'C') {
        coinCount++
    }

    for (command in commands) {
        var nextX = x
        var nextY = y

        when (command) {
            'U' -> nextY--
            'D' -> nextY++
            'L' -> nextX--
            'R' -> nextX++
        }

        if (nextY in board.indices && nextX in board[nextY].indices) {
            x = nextX
            y = nextY

            if (board[y][x] == 'C') {
                coinCount++
            }
        }
    }

    return coinCount
}
