package step07_string

fun main() {
    println(countChar("banana", 'a'))
    println(reverseText("kotlin"))
    println(isPalindrome("level"))
    println(sumDigitsInText("a1b2c3"))
}

// 문제 1. 문자열에서 특정 문자 개수 세기
// 핵심 개념: 문자열 순회, 개수 세기
// 유사 BOJ: 10808 알파벳 개수
// 유사 프로그래머스: 문자열 내 p와 y의 개수
fun countChar(text: String, target: Char): Int {
    // TODO: text를 한 글자씩 확인하며 target의 개수를 세세요.
    return 0
}

// 문제 2. 문자열 뒤집기
// 핵심 개념: 문자열 순회, 새 문자열 만들기
// 유사 BOJ: 2908 상수
// 유사 프로그래머스: 문자열 뒤집기
fun reverseText(text: String): String {
    // TODO: 뒤에서부터 읽어서 새 문자열을 만드세요.
    return ""
}

// 문제 3. 팰린드롬인지 확인하기
// 핵심 개념: 문자열 비교, 양끝 비교
// 유사 BOJ: 1259 팰린드롬수
// 유사 프로그래머스: 문자열 밀기
fun isPalindrome(text: String): Boolean {
    // TODO: 앞에서 읽은 문자열과 뒤에서 읽은 문자열이 같은지 확인하세요.
    return false
}

// 문제 4. 문자열 안 숫자들의 합 구하기
// 핵심 개념: 문자 판별, 자릿수 처리
// 유사 BOJ: 11720 숫자의 합
// 유사 프로그래머스: 숨어있는 숫자의 덧셈 (1)
fun sumDigitsInText(text: String): Int {
    // TODO: 숫자 문자만 골라서 정수로 바꾼 뒤 합계를 구하세요.
    return 0
}
