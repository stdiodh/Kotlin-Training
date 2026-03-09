package step10_mini_project

fun main() {
    val scores = mutableListOf<Int>()

    printMenuAnswer()
    addScoreAnswer(scores, 90)
    addScoreAnswer(scores, 75)
    println(buildSummaryAnswer(scores))
    println(highestScoreAnswer(scores))
    println(countPassedScoresAnswer(scores, 80))
}

fun printMenuAnswer() {
    println("=== Score Console ===")
    println("1. Add score")
    println("2. Show summary")
    println("3. Exit")
}

fun addScoreAnswer(scores: MutableList<Int>, score: Int) {
    scores.add(score)
}

fun buildSummaryAnswer(scores: List<Int>): String {
    if (scores.isEmpty()) {
        return "count=0, average=0.0"
    }

    var sum = 0
    for (score in scores) {
        sum += score
    }

    val average = sum.toDouble() / scores.size
    return "count=${scores.size}, average=$average"
}

fun highestScoreAnswer(scores: List<Int>): Int {
    if (scores.isEmpty()) {
        return 0
    }

    var highest = scores[0]

    for (score in scores) {
        if (score > highest) {
            highest = score
        }
    }

    return highest
}

fun countPassedScoresAnswer(scores: List<Int>, cutLine: Int): Int {
    var count = 0

    for (score in scores) {
        if (score >= cutLine) {
            count++
        }
    }

    return count
}
