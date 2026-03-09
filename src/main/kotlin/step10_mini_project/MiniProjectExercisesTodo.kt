package step10_mini_project

fun main() {
    val scores = mutableListOf<Int>()

    printMenu()
    addScore(scores, 90)
    addScore(scores, 75)
    println(buildSummary(scores))
    println(highestScore(scores))
    println(countPassedScores(scores, 80))
}

// 문제 1. 메뉴 출력 함수 만들기
// 핵심 개념: 콘솔 출력, 함수 분리
// 유사 BOJ: 2741 N 찍기
// 유사 프로그래머스: 직사각형 별찍기
fun printMenu() {
    // TODO: 간단한 메뉴 문구를 출력하세요.
}

// 문제 2. 점수 추가 함수 만들기
// 핵심 개념: MutableList 사용, 상태 변경
// 유사 BOJ: 10807 개수 세기
// 유사 프로그래머스: 배열의 평균값
fun addScore(scores: MutableList<Int>, score: Int) {
    // TODO: scores에 새 점수를 추가하세요.
}

// 문제 3. 전체 요약 문자열 만들기
// 핵심 개념: 함수 조합, 평균 계산, 문자열 만들기
// 유사 BOJ: 1546 평균
// 유사 프로그래머스: 평균 구하기
fun buildSummary(scores: List<Int>): String {
    // TODO: "count=2, average=82.5" 형태의 문자열을 반환하세요.
    return ""
}

// 문제 4. 최고 점수 찾기
// 핵심 개념: 반복문, 최댓값
// 유사 BOJ: 2562 최댓값
// 유사 프로그래머스: 가장 큰 수 찾기
fun highestScore(scores: List<Int>): Int {
    // TODO: scores가 비어 있으면 0을 반환하세요.
    return 0
}

// 문제 5. 기준 점수 이상인 학생 수 세기
// 핵심 개념: 조건 검사, 개수 세기
// 유사 BOJ: 10807 개수 세기
// 유사 프로그래머스: 중복된 숫자 개수
fun countPassedScores(scores: List<Int>, cutLine: Int): Int {
    // TODO: cutLine 이상인 점수 개수를 세세요.
    return 0
}
