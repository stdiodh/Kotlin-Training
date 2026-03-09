package step02_array

import java.io.StreamTokenizer

fun main() {
    val numbers = intArrayOf(3, 1, 4, 1, 5, 9)

    println("step02_array TODO")
    println(sumArray(numbers))
    println(averageArray(numbers))
    println(findMax(numbers))
    println(findMin(numbers))
    println(countOccurrences(numbers, 1))
    println(reverseCopy(numbers).contentToString())
}

// 문제 1. 배열의 합 구하기
// 핵심 개념: 배열 순회, 누적합
// 유사 BOJ: 11720 숫자의 합
// 유사 프로그래머스: 배열의 평균값
fun sumArray(numbers: IntArray): Int {
    // TODO: 배열의 모든 값을 더해서 반환하세요.
    var sum = 0
    for(i in numbers) {
        sum += i
    }

    return sum
}

// 문제 2. 배열의 평균 구하기
// 핵심 개념: 합계, 평균, 자료형 변환
// 유사 BOJ: 1546 평균
// 유사 프로그래머스: 평균 구하기
fun averageArray(numbers: IntArray): Double {
    // TODO: 합계를 구한 뒤 size로 나누어 평균을 구하세요.
    // TODO: 비어 있는 배열이면 0.0을 반환하세요.
    var ans = 0.0
    if(numbers.isEmpty()) {
        return 0.0
    }

    var sum = 0
    for(i in numbers) {

        sum += i
    }

    ans = sum.toDouble() / numbers.size

    return ans
}

// 문제 3. 배열의 최댓값 찾기
// 핵심 개념: 배열 순회, 비교
// 유사 BOJ: 2562 최댓값
// 유사 프로그래머스: 가장 큰 수 찾기
fun findMax(numbers: IntArray): Int {
    // TODO: 가장 큰 값을 찾아 반환하세요.
    var max = numbers[0]
    for(i in numbers) {
        if(i > max) {
            max = i
        }
    }

    return max
}

// 문제 4. 배열의 최솟값 찾기
// 핵심 개념: 배열 순회, 비교
// 유사 BOJ: 10818 최소, 최대
// 유사 프로그래머스: 제일 작은 수 제거하기
fun findMin(numbers: IntArray): Int {
    // TODO: 가장 작은 값을 찾아 반환하세요.
    var min = numbers[0]
    for(i in numbers) {
        if(i < min) {
            min = i
        }
    }

    return min
}

// 문제 5. target이 몇 번 나오는지 세기
// 핵심 개념: 배열 순회, 개수 세기
// 유사 BOJ: 10807 개수 세기
// 유사 프로그래머스: 중복된 숫자 개수
fun countOccurrences(numbers: IntArray, target: Int): Int {
    // TODO: numbers 안에서 target이 등장한 횟수를 세세요.
    var count = 0
    for(i in numbers) {
        if(i == target) {
            count++
        }
    }

    return count
}

// 문제 6. 배열을 뒤집은 새 배열 만들기
// 핵심 개념: 인덱스, 새 배열 만들기
// 유사 BOJ: 10811 바구니 뒤집기
// 유사 프로그래머스: 배열 뒤집기
fun reverseCopy(numbers: IntArray): IntArray {
    // TODO: 원본은 유지하고, 뒤집힌 새 배열을 만들어 반환하세요.

    return numbers.reversedArray()
}

fun `10811`() {
    // 유사 BOJ: 10811 바구니 뒤집기
    // import java.io.StreamTokenizer

    fun main() = with(StreamTokenizer(System.`in`.bufferedReader())) {
        fun nextInt() : Int { nextToken(); return nval.toInt() }

        val n = nextInt(); val m = nextInt()

        val intArr = IntArray(n) { it+1 }
        repeat(m) {
            var i = nextInt() - 1; var j = nextInt() - 1

            while(i < j) {
                val temp = intArr[i]
                intArr[i++] = intArr[j]
                intArr[j--] = temp
            }
        }

        intArr.forEach { print("$it ") }
    }

}

