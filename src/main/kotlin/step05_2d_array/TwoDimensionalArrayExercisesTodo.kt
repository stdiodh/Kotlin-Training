package step05_2d_array

fun main() {
    val grid = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6)
    )

    println(sumAll(grid))
    println(rowSums(grid).contentToString())
    println(columnSums(grid).contentToString())
    println(maxInGrid(grid))
}

// 문제 1. 2차원 배열 전체 합 구하기
// 핵심 개념: 2차원 배열 순회, 중첩 반복문
// 유사 BOJ: 2738 행렬 덧셈
// 유사 프로그래머스: 행렬의 덧셈
fun sumAll(grid: Array<IntArray>): Int {
    // TODO: 모든 칸을 순회하며 합계를 구하세요.
    return 0
}

// 문제 2. 각 행의 합 구하기
// 핵심 개념: 행 단위 순회, 배열 만들기
// 유사 BOJ: 2738 행렬 덧셈
// 유사 프로그래머스: 행렬의 덧셈
fun rowSums(grid: Array<IntArray>): IntArray {
    // TODO: 각 행의 합을 새 배열에 담아 반환하세요.
    return intArrayOf()
}

// 문제 3. 각 열의 합 구하기
// 핵심 개념: 열 기준 순회, 인덱스 이해
// 유사 BOJ: 2566 최댓값
// 유사 프로그래머스: 행렬의 덧셈
fun columnSums(grid: Array<IntArray>): IntArray {
    // TODO: 각 열의 합을 새 배열에 담아 반환하세요.
    return intArrayOf()
}

// 문제 4. 2차원 배열의 최댓값 찾기
// 핵심 개념: 2차원 배열 순회, 비교
// 유사 BOJ: 2566 최댓값
// 유사 프로그래머스: 가장 큰 수 찾기
fun maxInGrid(grid: Array<IntArray>): Int {
    // TODO: 모든 칸 중 가장 큰 값을 반환하세요.
    return 0
}
