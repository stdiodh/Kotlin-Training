package step09_refactor

fun main() {
    println(formatScoreReport("Kim", intArrayOf(80, 90, 100)))
    println(analyzeNumber(1234))
    println(buildPurchaseSummary(intArrayOf(1200, 3500, 700)))
}

// 문제 1. 점수 리포트 만들기
// 핵심 개념: 함수 분리, 재사용, 평균 계산
// 유사 BOJ: 1546 평균
// 유사 프로그래머스: 평균 구하기
fun formatScoreReport(name: String, scores: IntArray): String {
    // TODO: 아래 helper 함수를 활용해서 "Kim: average=90.0, grade=A" 형태로 만드세요.
    return ""
}

// 문제 1-1. 점수 합계 함수 만들기
// 핵심 개념: 함수 분리, 누적합
// 유사 BOJ: 8393 합
// 유사 프로그래머스: 배열의 평균값
fun sumScores(scores: IntArray): Int {
    // TODO: 점수 합계를 구하세요.
    return 0
}

// 문제 1-2. 점수 평균 함수 만들기
// 핵심 개념: 함수 재사용, 평균 계산
// 유사 BOJ: 1546 평균
// 유사 프로그래머스: 평균 구하기
fun averageScores(scores: IntArray): Double {
    // TODO: sumScores를 재사용해서 평균을 구하세요.
    return 0.0
}

// 문제 1-3. 평균으로 학점 구하기
// 핵심 개념: 조건문, 함수 분리
// 유사 BOJ: 9498 시험 성적
// 유사 프로그래머스: 조건에 맞게 수열 변환하기 1
fun gradeFromAverage(average: Double): String {
    // TODO: 90 이상 A, 80 이상 B, 70 이상 C, 나머지는 D를 반환하세요.
    return ""
}

// 문제 2. 숫자 분석 문자열 만들기
// 핵심 개념: 함수 분리, 책임 나누기
// 유사 BOJ: 2577 숫자의 개수
// 유사 프로그래머스: 자릿수 더하기
fun analyzeNumber(n: Int): String {
    // TODO: 아래 helper 함수를 사용해 "even=true, digitSum=10" 형태로 만드세요.
    return ""
}

// 문제 2-1. 짝수 판별 함수 만들기
// 핵심 개념: 함수 분리, 나머지 연산
// 유사 BOJ: 9498 시험 성적
// 유사 프로그래머스: 짝수와 홀수
fun isEvenNumber(n: Int): Boolean {
    // TODO: 짝수인지 판별하세요.
    return false
}

// 문제 2-2. 자릿수 합 함수 만들기
// 핵심 개념: 함수 분리, 반복문, 자릿수 처리
// 유사 BOJ: 11720 숫자의 합
// 유사 프로그래머스: 자릿수 더하기
fun digitSum(n: Int): Int {
    // TODO: 각 자릿수의 합을 구하세요.
    return 0
}

// 문제 3. 구매 요약 문자열 만들기
// 핵심 개념: 함수화, 중복 제거, 최댓값 찾기
// 유사 BOJ: 2562 최댓값
// 유사 프로그래머스: 가장 큰 수 찾기
fun buildPurchaseSummary(prices: IntArray): String {
    // TODO: totalPrice, highestPrice helper를 사용해 요약 문자열을 만드세요.
    return ""
}

// 문제 3-1. 전체 금액 합계 함수 만들기
// 핵심 개념: 함수 분리, 누적합
// 유사 BOJ: 8393 합
// 유사 프로그래머스: 배열의 평균값
fun totalPrice(prices: IntArray): Int {
    // TODO: 전체 금액을 더하세요.
    return 0
}

// 문제 3-2. 최고 금액 함수 만들기
// 핵심 개념: 함수 분리, 최댓값 탐색
// 유사 BOJ: 2562 최댓값
// 유사 프로그래머스: 가장 큰 수 찾기
fun highestPrice(prices: IntArray): Int {
    // TODO: 가장 비싼 금액을 찾으세요.
    return 0
}
