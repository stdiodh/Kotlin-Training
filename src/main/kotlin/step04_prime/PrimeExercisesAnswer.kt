package step04_prime

fun main() {
    println(isPrimeAnswer(17))
    println(countPrimesUpToAnswer(20))
    println(listPrimesUpToAnswer(20).contentToString())
    println(nextPrimeAnswer(20))
}

fun isPrimeAnswer(n: Int): Boolean {
    if (n < 2) {
        return false
    }

    var divisorCount = 0

    for (candidate in 1..n) {
        if (n % candidate == 0) {
            divisorCount++
        }
    }

    return divisorCount == 2
}

fun countPrimesUpToAnswer(n: Int): Int {
    var count = 0

    for (number in 1..n) {
        if (isPrimeAnswer(number)) {
            count++
        }
    }

    return count
}

fun listPrimesUpToAnswer(n: Int): IntArray {
    val primes = mutableListOf<Int>()

    for (number in 1..n) {
        if (isPrimeAnswer(number)) {
            primes.add(number)
        }
    }

    return primes.toIntArray()
}

fun nextPrimeAnswer(n: Int): Int {
    var current = n

    while (true) {
        if (isPrimeAnswer(current)) {
            return current
        }
        current++
    }
}
