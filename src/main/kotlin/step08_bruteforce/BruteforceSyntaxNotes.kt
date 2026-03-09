package step08_bruteforce

fun main() {
    BruteforceSyntaxNotes.showExamples()
}

object BruteforceSyntaxNotes {
    fun showExamples() {
        val numbers = intArrayOf(1, 3, 5, 7)
        var best = 0

        for (i in numbers.indices) {
            for (j in i + 1 until numbers.size) {
                val sum = numbers[i] + numbers[j]
                if (sum > best) {
                    best = sum
                }
            }
        }

        println("두 수를 골라 만들 수 있는 가장 큰 합 = $best")
    }
}
