# Kotlin Basic Training

## 프로젝트 목적

이 저장소는 Kotlin 콘솔 프로젝트를 기준으로 기본 문법과 문제 해결 감각을 단계별로 연습하기 위한 학습용 저장소입니다.
각 step은 한 가지 주제만 다루고, 같은 형태를 반복하면서 기본기를 쌓을 수 있도록 구성했습니다.

## 학습 방식

1. `SyntaxNotes` 파일에서 핵심 문법과 가장 짧은 예제를 확인합니다.
2. `ExercisesTodo` 파일에서 TODO 주석을 보고 직접 구현합니다.
3. 구현이 끝나면 `ExercisesAnswer` 파일과 비교합니다.
4. 각 문제 아래의 유사 BOJ / 프로그래머스 문제로 확장합니다.

## Step 목록

1. `step01_loop`: 반복문
2. `step02_array`: 1차원 배열
3. `step03_divisor_multiple`: 약수와 배수
4. `step04_prime`: 소수
5. `step05_2d_array`: 2차원 배열
6. `step06_simulation`: 시뮬레이션
7. `step07_string`: 문자열
8. `step08_bruteforce`: 완전탐색
9. `step09_refactor`: 함수화와 리팩토링
10. `step10_mini_project`: 미니 콘솔 프로젝트

## 기본 구조

각 step은 아래 구조를 공통으로 사용합니다.

```text
src/main/kotlin/stepXX_topic/
  TopicSyntaxNotes.kt
  TopicExercisesTodo.kt
  TopicExercisesAnswer.kt
```

예시:

```text
src/main/kotlin/step01_loop/
  LoopSyntaxNotes.kt
  LoopExercisesTodo.kt
  LoopExercisesAnswer.kt
```

## 파일 역할 규칙

- `SyntaxNotes`
  - 핵심 문법과 짧은 실행 예제를 담습니다.
  - 설명을 길게 늘리지 않고, step 주제에 필요한 기본만 보여 줍니다.
- `ExercisesTodo`
  - 직접 구현할 함수 시그니처, 문제 설명, TODO 주석만 둡니다.
  - 핵심 로직은 비워 두거나 임시 반환값으로 남깁니다.
  - 정답 구현은 넣지 않습니다.
- `ExercisesAnswer`
  - TODO와 같은 문제를 읽기 쉬운 정답 코드로 구현합니다.
  - 비교 학습을 위해 과한 축약 문법은 피합니다.

## TODO -> 직접 구현 -> ANSWER 비교 방식

- `SyntaxNotes`: 해당 step의 핵심 개념을 빠르게 확인합니다.
- `ExercisesTodo`: 직접 손으로 구현합니다.
- `ExercisesAnswer`: 구현 후 비교용으로 확인합니다.

권장 순서:

1. `SyntaxNotes` 읽기
2. `ExercisesTodo` 구현
3. 직접 실행해서 확인
4. `ExercisesAnswer`와 비교
5. 회고 기록

## 실전 문제로 확장하는 방식

각 TODO 문제에는 아래 정보가 함께 들어 있습니다.

- 핵심 개념
- 유사 BOJ 문제 번호와 제목
- 유사 프로그래머스 문제 이름

이 연결은 정확한 1:1 매칭이 아니라, 비슷한 감각의 기초 문제를 이어서 풀 수 있도록 돕는 참고용입니다.
저장소 안에서 함수 단위 연습을 끝낸 뒤, 연결된 BOJ / 프로그래머스 문제로 입력 처리와 출력 형식까지 확장하는 방식으로 공부하면 됩니다.

## 브랜치 전략

step별로 브랜치를 분리해 학습 로그를 남기는 방식을 권장합니다.

- `step01-loop-basic`
- `step02-array-basic`
- `step03-divisor-multiple`
- `step04-prime-basic`
- `step05-two-dimensional-array`
- `step06-grid-simulation`
- `step07-string-basic`
- `step08-bruteforce-basic`
- `step09-function-refactor`
- `step10-mini-console-project`

권장 흐름:

1. `main`에서 기본 템플릿과 정답 파일을 유지합니다.
2. 학습을 시작할 때 해당 step 브랜치를 만듭니다.
3. TODO를 직접 채우고 커밋을 남깁니다.
4. step이 끝나면 회고를 남기고 다음 단계로 넘어갑니다.

## 커밋 메시지 예시

- `docs: 학습용 README 정리`
- `step01: 반복문 syntax notes 예제 추가`
- `step01: TODO 문제 3개 직접 풀이`
- `step02: 배열 최댓값 문제 해결`
- `step04: 소수 판별 로직 복습`
- `step10: 미니 프로젝트 메뉴 흐름 정리`

## step 회고 템플릿

아래 템플릿을 복사해서 step별로 기록해도 좋습니다.

```md
### stepXX 회고

- 학습 주제:
- 새로 익힌 문법:
- 헷갈렸던 부분:
- TODO에서 막힌 문제:
- ANSWER와 비교하며 배운 점:
- 추가로 풀어본 BOJ / 프로그래머스:
- 다음 step 전에 보완할 점:
```

## 실행 방법

프로젝트 소개 문구를 보려면 아래 명령을 실행합니다.

```bash
./gradlew run
```

각 step 파일은 IDE에서 개별 실행하거나, 필요한 함수만 골라 직접 호출하면서 학습하면 됩니다.
