package step01_loop

fun main() {
    println("step01_loop ANSWER")
    println(sumFromOneToNAnswer(5))
    println(buildCountDownAnswer(5))
    println(sumEvenNumbersAnswer(10))
    println(buildMultiplicationTableAnswer(3))
    println(buildRightTriangleAnswer(4))
    println(countClapsIn369Answer(40))
}

fun sumFromOneToNAnswer(n: Int): Int {
    var sum = 0

    for (number in 1..n) {
        sum += number
    }

    return sum
}

fun buildCountDownAnswer(start: Int): String {
    val builder = StringBuilder()

    for (number in start downTo 1) {
        builder.append(number)
        if (number != 1) {
            builder.append(" ")
        }
    }

    return builder.toString()
}

fun sumEvenNumbersAnswer(limit: Int): Int {
    var sum = 0

    for (number in 1..limit) {
        if (number % 2 == 0) {
            sum += number
        }
    }

    return sum
}

fun buildMultiplicationTableAnswer(number: Int): String {
    val builder = StringBuilder()

    for (multiplier in 1..9) {
        builder.append(number)
        builder.append(" x ")
        builder.append(multiplier)
        builder.append(" = ")
        builder.append(number * multiplier)

        if (multiplier != 9) {
            builder.append("\n")
        }
    }

    return builder.toString()
}

fun buildRightTriangleAnswer(height: Int): String {
    val builder = StringBuilder()

    for (row in 1..height) {
        for (column in 1..row) {
            builder.append("*")
        }

        if (row != height) {
            builder.append("\n")
        }
    }

    return builder.toString()
}

fun countClapsIn369Answer(limit: Int): Int {
    var clapCount = 0

    for (number in 1..limit) {
        var current = number

        while (current > 0) {
            val digit = current % 10
            if (digit == 3 || digit == 6 || digit == 9) {
                clapCount++
            }
            current /= 10
        }
    }

    return clapCount
}
