package step09_refactor

fun main() {
    println(formatScoreReportAnswer("Kim", intArrayOf(80, 90, 100)))
    println(analyzeNumberAnswer(1234))
    println(buildPurchaseSummaryAnswer(intArrayOf(1200, 3500, 700)))
}

fun formatScoreReportAnswer(name: String, scores: IntArray): String {
    val average = averageScoresAnswer(scores)
    val grade = gradeFromAverageAnswer(average)
    return "$name: average=$average, grade=$grade"
}

fun sumScoresAnswer(scores: IntArray): Int {
    var sum = 0

    for (score in scores) {
        sum += score
    }

    return sum
}

fun averageScoresAnswer(scores: IntArray): Double {
    if (scores.isEmpty()) {
        return 0.0
    }

    return sumScoresAnswer(scores).toDouble() / scores.size
}

fun gradeFromAverageAnswer(average: Double): String {
    if (average >= 90) {
        return "A"
    }
    if (average >= 80) {
        return "B"
    }
    if (average >= 70) {
        return "C"
    }
    return "D"
}

fun analyzeNumberAnswer(n: Int): String {
    val even = isEvenNumberAnswer(n)
    val sum = digitSumAnswer(n)
    return "even=$even, digitSum=$sum"
}

fun isEvenNumberAnswer(n: Int): Boolean {
    return n % 2 == 0
}

fun digitSumAnswer(n: Int): Int {
    var current = n
    var sum = 0

    while (current > 0) {
        sum += current % 10
        current /= 10
    }

    return sum
}

fun buildPurchaseSummaryAnswer(prices: IntArray): String {
    val total = totalPriceAnswer(prices)
    val highest = highestPriceAnswer(prices)
    return "total=$total, highest=$highest"
}

fun totalPriceAnswer(prices: IntArray): Int {
    var sum = 0

    for (price in prices) {
        sum += price
    }

    return sum
}

fun highestPriceAnswer(prices: IntArray): Int {
    var highest = prices[0]

    for (price in prices) {
        if (price > highest) {
            highest = price
        }
    }

    return highest
}
