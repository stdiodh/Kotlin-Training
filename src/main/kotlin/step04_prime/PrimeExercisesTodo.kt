package step04_prime

fun main() {
    println(isPrime(17))
    println(countPrimesUpTo(20))
    println(listPrimesUpTo(20).contentToString())
    println(nextPrime(20))
}

// 문제 1. n이 소수인지 판별하기
// 핵심 개념: 약수 개수, 반복문, 조건문
// 유사 BOJ: 1978 소수 찾기
// 유사 프로그래머스: 소수 찾기
fun isPrime(n: Int): Boolean {
    // TODO: 1 이하는 소수가 아닙니다. 약수가 2개인지 확인하세요.
    return false
}

// 문제 2. 1부터 n까지의 소수 개수 세기
// 핵심 개념: 소수 판별, 반복문, 개수 세기
// 유사 BOJ: 1978 소수 찾기
// 유사 프로그래머스: 소수 찾기
fun countPrimesUpTo(n: Int): Int {
    // TODO: 1부터 n까지 검사하며 소수 개수를 세세요.
    return 0
}

// 문제 3. 1부터 n까지의 소수 목록 만들기
// 핵심 개념: 소수 판별, 배열 만들기
// 유사 BOJ: 1929 소수 구하기
// 유사 프로그래머스: 소수 찾기
fun listPrimesUpTo(n: Int): IntArray {
    // TODO: 소수만 새 배열에 담아 반환하세요.
    return intArrayOf()
}

// 문제 4. n 이상인 가장 작은 소수 찾기
// 핵심 개념: 반복문, 소수 판별
// 유사 BOJ: 4134 다음 소수
// 유사 프로그래머스: 소수 찾기
fun nextPrime(n: Int): Int {
    // TODO: n부터 시작해서 처음 만나는 소수를 반환하세요.
    return 0
}
