package step09_refactor

fun main() {
    RefactorSyntaxNotes.showExamples()
}

object RefactorSyntaxNotes {
    fun showExamples() {
        val scores = intArrayOf(70, 80, 90)
        println(buildScoreReport(scores))
    }

    private fun buildScoreReport(scores: IntArray): String {
        val average = calculateAverage(scores)
        val grade = gradeFromAverage(average)
        return "average=$average, grade=$grade"
    }

    private fun calculateAverage(scores: IntArray): Double {
        var sum = 0
        for (score in scores) {
            sum += score
        }
        return sum.toDouble() / scores.size
    }

    private fun gradeFromAverage(average: Double): String {
        return if (average >= 90) "A" else "B"
    }
}
