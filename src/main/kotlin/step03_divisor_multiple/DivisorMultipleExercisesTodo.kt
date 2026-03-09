package step03_divisor_multiple

fun main() {
    println(isMultiple(12, 3))
    println(findDivisors(12).contentToString())
    println(countDivisors(12))
    println(sumOfDivisors(12))
}

// 문제 1. a가 b의 배수인지 확인하기
// 핵심 개념: 나머지 연산, 배수 판별
// 유사 BOJ: 5086 배수와 약수
// 유사 프로그래머스: n의 배수
fun isMultiple(a: Int, b: Int): Boolean {
    // TODO: b가 0이면 false를 반환하고, 아니면 배수 여부를 판단하세요.
    return false
}

// 문제 2. n의 약수들을 배열로 구하기
// 핵심 개념: 반복문, 약수 판별
// 유사 BOJ: 2501 약수 구하기
// 유사 프로그래머스: 약수 구하기
fun findDivisors(n: Int): IntArray {
    // TODO: 1부터 n까지 확인하며 약수만 담은 새 배열을 반환하세요.
    return intArrayOf()
}

// 문제 3. n의 약수 개수 세기
// 핵심 개념: 반복문, 조건 검사, 개수 세기
// 유사 BOJ: 2501 약수 구하기
// 유사 프로그래머스: 약수의 개수와 덧셈
fun countDivisors(n: Int): Int {
    // TODO: 약수의 개수를 세어 반환하세요.
    return 0
}

// 문제 4. n의 약수 합 구하기
// 핵심 개념: 약수 판별, 누적합
// 유사 BOJ: 9506 약수들의 합
// 유사 프로그래머스: 약수의 합
fun sumOfDivisors(n: Int): Int {
    // TODO: 약수만 골라서 합계를 구하세요.
    return 0
}
