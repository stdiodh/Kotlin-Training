package step10_mini_project

fun main() {
    MiniProjectSyntaxNotes.showExamples()
}

object MiniProjectSyntaxNotes {
    fun showExamples() {
        val scores = mutableListOf<Int>()

        scores.add(80)
        scores.add(95)

        println("메뉴 예시")
        println("1. 점수 추가")
        println("2. 요약 보기")

        val command = "summary"
        when (command) {
            "add" -> println("점수 추가 로직")
            "summary" -> println("현재 점수 = $scores")
            else -> println("알 수 없는 명령")
        }
    }
}
