package step08_bruteforce

fun main() {
    println(bestBlackjackSumAnswer(intArrayOf(5, 6, 7, 8, 9), 21))
    println(findGeneratorAnswer(216))
    println(countPairsWithSumAnswer(intArrayOf(1, 2, 3, 4, 5), 6))
}

fun bestBlackjackSumAnswer(cards: IntArray, target: Int): Int {
    var best = 0

    for (i in cards.indices) {
        for (j in i + 1 until cards.size) {
            for (k in j + 1 until cards.size) {
                val sum = cards[i] + cards[j] + cards[k]
                if (sum <= target && sum > best) {
                    best = sum
                }
            }
        }
    }

    return best
}

fun findGeneratorAnswer(target: Int): Int {
    for (number in 1..target) {
        var sum = number
        var current = number

        while (current > 0) {
            sum += current % 10
            current /= 10
        }

        if (sum == target) {
            return number
        }
    }

    return 0
}

fun countPairsWithSumAnswer(numbers: IntArray, target: Int): Int {
    var count = 0

    for (i in numbers.indices) {
        for (j in i + 1 until numbers.size) {
            if (numbers[i] + numbers[j] == target) {
                count++
            }
        }
    }

    return count
}
