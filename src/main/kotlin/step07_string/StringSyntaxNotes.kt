package step07_string

fun main() {
    StringSyntaxNotes.showExamples()
}

object StringSyntaxNotes {
    fun showExamples() {
        val text = "Kotlin"

        println("length = ${text.length}")
        println("첫 글자 = ${text[0]}")
        println("뒤집기 = ${text.reversed()}")

        for (character in text) {
            print("$character ")
        }
        println()
    }
}
