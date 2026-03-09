package step01_loop

fun main() {
    println("step01_loop TODO")
    println(sumFromOneToN(5))
    println(buildCountDown(5))
    println(sumEvenNumbers(10))
    println(buildMultiplicationTable(3))
    println(buildRightTriangle(4))
    println(countClapsIn369(40))
}

// 문제 1. 1부터 n까지의 합
// 핵심 개념: 반복문, 누적합
// 유사 BOJ: 8393 합
// 유사 프로그래머스: 두 정수 사이의 합
fun sumFromOneToN(n: Int): Int {
    // TODO: 1부터 n까지 반복하면서 합계를 누적하세요.
    var answer = 0
    for(i in 1 .. n) {
        answer += i
    }

    return answer
}

// 문제 2. start부터 1까지 거꾸로 문자열 만들기
// 핵심 개념: downTo, 문자열 누적
// 유사 BOJ: 2742 기찍 N
// 유사 프로그래머스: 카운트 다운
fun buildCountDown(start: Int): String {
    // TODO: "5 4 3 2 1" 형태의 문자열을 만드세요.
    val sb = StringBuilder()
    for(i in start downTo 1) {
        sb.append("$i" )
    }
    return sb.toString()
}

// 문제 3. 1부터 limit까지의 짝수 합 구하기
// 핵심 개념: 조건문, 반복문, 누적합
// 유사 BOJ: 8393 합
// 유사 프로그래머스: 짝수의 합
fun sumEvenNumbers(limit: Int): Int {
    // TODO: 짝수일 때만 합계에 더하세요.
    var answer = 0
    for(i in 1 .. limit) {
        if(i % 2 == 0) {
            answer += i
        }
    }
    return answer
}

// 문제 4. 구구단 한 단 만들기
// 핵심 개념: 반복문, 규칙 출력
// 유사 BOJ: 2739 구구단
// 유사 프로그래머스: 직사각형 별찍기
fun buildMultiplicationTable(number: Int): String {
    // TODO: "3 x 1 = 3"부터 "3 x 9 = 27"까지 줄바꿈으로 연결하세요.
    val sb = StringBuilder()
    for(i in 1 .. 9) {
        val mul = number * i
        sb.appendLine("$number * $i = $mul")
    }
    return sb.toString()
}

// 문제 5. 높이 height인 직각삼각형 만들기
// 핵심 개념: 중첩 반복문, 패턴 출력
// 유사 BOJ: 2438 별 찍기 - 1
// 유사 프로그래머스: 직각삼각형 출력하기
fun buildRightTriangle(height: Int): String {
    // TODO: 첫 줄은 *, 둘째 줄은 ** 형태로 누적해서 만드세요.
    val sb = StringBuilder()
    for (i in 1.. height) {
        sb.appendLine("*".repeat(i))
    }
    return sb.toString()
}

// 문제 6. 1부터 limit까지 369 박수 횟수 세기
// 핵심 개념: 반복문, 조건 검사, 자릿수 확인
// 유사 BOJ: 17614 369
// 유사 프로그래머스: 369게임
fun countClapsIn369(limit: Int): Int {
    // TODO: 숫자 안에 3, 6, 9가 들어 있는 개수를 세세요.
    var count = 0
    for(i in 1 ..limit) {
        var current = i
        while(current > 0) {
            val digit = current % 10
            if(digit == 3 || digit == 6 || digit == 9) {
                count+=1
            }
            current /= 10
        }
    }
    return count
}
