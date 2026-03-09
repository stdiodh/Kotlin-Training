package step07_string

fun main() {
    println(countCharAnswer("banana", 'a'))
    println(reverseTextAnswer("kotlin"))
    println(isPalindromeAnswer("level"))
    println(sumDigitsInTextAnswer("a1b2c3"))
}

fun countCharAnswer(text: String, target: Char): Int {
    var count = 0

    for (character in text) {
        if (character == target) {
            count++
        }
    }

    return count
}

fun reverseTextAnswer(text: String): String {
    val builder = StringBuilder()

    for (index in text.lastIndex downTo 0) {
        builder.append(text[index])
    }

    return builder.toString()
}

fun isPalindromeAnswer(text: String): Boolean {
    return text == reverseTextAnswer(text)
}

fun sumDigitsInTextAnswer(text: String): Int {
    var sum = 0

    for (character in text) {
        if (character in '0'..'9') {
            sum += character.digitToInt()
        }
    }

    return sum
}
