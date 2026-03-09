package step02_array

fun main() {
    val numbers = intArrayOf(3, 1, 4, 1, 5, 9)

    println("step02_array ANSWER")
    println(sumArrayAnswer(numbers))
    println(averageArrayAnswer(numbers))
    println(findMaxAnswer(numbers))
    println(findMinAnswer(numbers))
    println(countOccurrencesAnswer(numbers, 1))
    println(reverseCopyAnswer(numbers).contentToString())
}

fun sumArrayAnswer(numbers: IntArray): Int {
    var sum = 0

    for (number in numbers) {
        sum += number
    }

    return sum
}

fun averageArrayAnswer(numbers: IntArray): Double {
    if (numbers.isEmpty()) {
        return 0.0
    }

    val sum = sumArrayAnswer(numbers)
    return sum.toDouble() / numbers.size
}

fun findMaxAnswer(numbers: IntArray): Int {
    var max = numbers[0]

    for (number in numbers) {
        if (number > max) {
            max = number
        }
    }

    return max
}

fun findMinAnswer(numbers: IntArray): Int {
    var min = numbers[0]

    for (number in numbers) {
        if (number < min) {
            min = number
        }
    }

    return min
}

fun countOccurrencesAnswer(numbers: IntArray, target: Int): Int {
    var count = 0

    for (number in numbers) {
        if (number == target) {
            count++
        }
    }

    return count
}

fun reverseCopyAnswer(numbers: IntArray): IntArray {
    val reversed = IntArray(numbers.size)

    for (index in numbers.indices) {
        reversed[index] = numbers[numbers.lastIndex - index]
    }

    return reversed
}
