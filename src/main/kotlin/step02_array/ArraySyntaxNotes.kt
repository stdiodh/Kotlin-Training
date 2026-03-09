package step02_array

fun main() {
    ArraySyntaxNotes.showExamples()
}

object ArraySyntaxNotes {
    fun showExamples() {
        val scores = intArrayOf(80, 90, 75, 100)

        println("배열 전체 출력")
        println(scores.contentToString())

        println("인덱스로 순회")
        for (index in scores.indices) {
            println("scores[$index] = ${scores[index]}")
        }

        var sum = 0
        var max = scores[0]
        var min = scores[0]

        for (score in scores) {
            sum += score

            if (score > max) {
                max = score
            }

            if (score < min) {
                min = score
            }
        }

        val average = sum.toDouble() / scores.size

        println("sum = $sum")
        println("average = $average")
        println("max = $max")
        println("min = $min")
    }
}
