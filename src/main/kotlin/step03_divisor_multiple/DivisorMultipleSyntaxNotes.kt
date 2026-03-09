package step03_divisor_multiple

fun main() {
    DivisorMultipleSyntaxNotes.showExamples()
}

object DivisorMultipleSyntaxNotes {
    fun showExamples() {
        val number = 12

        println("12의 약수 찾기")
        for (candidate in 1..number) {
            if (number % candidate == 0) {
                print("$candidate ")
            }
        }
        println()

        println("12는 3의 배수인가? ${number % 3 == 0}")
        println("12는 5의 배수인가? ${number % 5 == 0}")
    }
}
