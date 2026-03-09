package step04_prime

fun main() {
    PrimeSyntaxNotes.showExamples()
}

object PrimeSyntaxNotes {
    fun showExamples() {
        val number = 17
        var divisorCount = 0

        for (candidate in 1..number) {
            if (number % candidate == 0) {
                divisorCount++
            }
        }

        println("$number 의 약수 개수 = $divisorCount")
        println("약수 개수가 2개면 소수입니다.")
    }
}
