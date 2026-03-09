package step08_bruteforce

fun main() {
    println(bestBlackjackSum(intArrayOf(5, 6, 7, 8, 9), 21))
    println(findGenerator(216))
    println(countPairsWithSum(intArrayOf(1, 2, 3, 4, 5), 6))
}

// 문제 1. 세 장을 골라 target 이하의 최대 합 구하기
// 핵심 개념: 완전탐색, 3중 반복문
// 유사 BOJ: 2798 블랙잭
// 유사 프로그래머스: 모의고사
fun bestBlackjackSum(cards: IntArray, target: Int): Int {
    // TODO: 서로 다른 세 장을 모두 확인해서 가장 좋은 합을 찾으세요.
    return 0
}

// 문제 2. 분해합 생성자 찾기
// 핵심 개념: 완전탐색, 자리수 합
// 유사 BOJ: 2231 분해합
// 유사 프로그래머스: 카펫
fun findGenerator(target: Int): Int {
    // TODO: 가장 작은 생성자를 찾고, 없으면 0을 반환하세요.
    return 0
}

// 문제 3. 합이 target이 되는 두 수 쌍 개수 세기
// 핵심 개념: 완전탐색, 2중 반복문
// 유사 BOJ: 3273 두 수의 합
// 유사 프로그래머스: 두 개 뽑아서 더하기
fun countPairsWithSum(numbers: IntArray, target: Int): Int {
    // TODO: i < j 인 두 수만 세세요.
    return 0
}
