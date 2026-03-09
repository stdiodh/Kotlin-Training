package step06_simulation

fun main() {
    println(moveOnLine("RRLRL"))
    println(finalPosition("UURDDL"))
    println(countValidMovesInBoard("RRUULLDD", 3, 3))
    println(collectCoins(arrayOf(charArrayOf('C', '.', 'C'), charArrayOf('.', 'C', '.')), "RRD").toString())
}

// 문제 1. 좌우 이동 문자열을 따라 최종 위치 구하기
// 핵심 개념: 시뮬레이션, 상태 업데이트
// 유사 BOJ: 1347 미로 만들기
// 유사 프로그래머스: 캐릭터의 좌표
fun moveOnLine(commands: String): Int {
    // TODO: 'L'은 -1, 'R'은 +1로 처리해서 최종 위치를 반환하세요.
    return 0
}

// 문제 2. 상하좌우 이동 후 최종 좌표 구하기
// 핵심 개념: 좌표 시뮬레이션, when
// 유사 BOJ: 1347 미로 만들기
// 유사 프로그래머스: 캐릭터의 좌표
fun finalPosition(commands: String): Pair<Int, Int> {
    // TODO: 시작 위치는 (0, 0)입니다.
    return Pair(0, 0)
}

// 문제 3. 보드 밖으로 나가는 명령은 무시하고 유효한 이동 횟수 세기
// 핵심 개념: 경계 체크, 시뮬레이션
// 유사 BOJ: 14503 로봇 청소기
// 유사 프로그래머스: 공원 산책
fun countValidMovesInBoard(commands: String, width: Int, height: Int): Int {
    // TODO: 시작 위치는 (0, 0)이고 범위는 0..width-1, 0..height-1 입니다.
    return 0
}

// 문제 4. 이동하면서 코인(C)을 몇 개 먹는지 세기
// 핵심 개념: 격자 시뮬레이션, 좌표 이동
// 유사 BOJ: 2174 로봇 시뮬레이션
// 유사 프로그래머스: 공원 산책
fun collectCoins(board: Array<CharArray>, commands: String): Int {
    // TODO: 시작 위치는 (0, 0)이고, 현재 칸과 이동한 칸의 'C'를 세세요.
    return 0
}
