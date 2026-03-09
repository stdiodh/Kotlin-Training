package step03_divisor_multiple

fun main() {
    println(isMultipleAnswer(12, 3))
    println(findDivisorsAnswer(12).contentToString())
    println(countDivisorsAnswer(12))
    println(sumOfDivisorsAnswer(12))
}

fun isMultipleAnswer(a: Int, b: Int): Boolean {
    if (b == 0) {
        return false
    }

    return a % b == 0
}

fun findDivisorsAnswer(n: Int): IntArray {
    val divisors = mutableListOf<Int>()

    for (candidate in 1..n) {
        if (n % candidate == 0) {
            divisors.add(candidate)
        }
    }

    return divisors.toIntArray()
}

fun countDivisorsAnswer(n: Int): Int {
    var count = 0

    for (candidate in 1..n) {
        if (n % candidate == 0) {
            count++
        }
    }

    return count
}

fun sumOfDivisorsAnswer(n: Int): Int {
    var sum = 0

    for (candidate in 1..n) {
        if (n % candidate == 0) {
            sum += candidate
        }
    }

    return sum
}
