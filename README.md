# java-coding-test

Coding Test Hub 2.0 — 직접 작성한 코딩테스트 풀이와 학습 기록.

## 플랫폼 및 저장 경로

| 플랫폼 | 문제 파일 예시 | 시작 템플릿 |
| --- | --- | --- |
| Codetree | `codetree/novice-low/chapter-08-2d-array/lesson-01-input/CT_slug/Main.java` | `templates/codetree/Main.java` |
| Baekjoon | `baekjoon/step-01-io-arithmetic/BOJ_번호_문제명/Main.java` | `templates/baekjoon/Main.java` |
| SWEA | `swea/d1/SWEA_번호_문제명/Solution.java` | `templates/swea/Solution.java` |
| Programmers | `programmers/lv0/PG_번호_문제명.java` | `templates/programmers/Solution.java` |

코드트리와 백준은 Java 전용으로 학습합니다. LeetCode는 사용하지 않습니다. 프로그래머스와 SWEA는 기존 레벨 구조를 유지합니다. 기존 풀이와 notes는 보존합니다.

## 코드트리와 백준 분류 규칙

- 코드트리: codetree/Trail/chapter-NN-slug/lesson-NN-slug/CT_공식문제slug/Main.java. Trail은 novice-low, novice-mid, novice-high, intermediate-low, intermediate-mid, intermediate-high 중 하나입니다. 과정 밖 문제는 codetree/unsorted/CT_slug/Main.java. Chapter와 Lesson의 번호는 실제 화면 번호, 이름은 소문자 영문 하이픈 slug를 사용합니다. 동일 문제는 위치를 중복 생성하지 않습니다.
- 백준: baekjoon/step-NN-slug/BOJ_번호_문제명/Main.java. 공식 단계별 문제 풀이의 단계 번호를 우선합니다. 단계 외 문제는 baekjoon/extra/BOJ_번호_문제명/Main.java. 난이도(Bronze V 등)는 폴더가 아닌 [Level] 메타데이터에 기록합니다. 같은 단계의 폴더명은 아래 표 또는 기존 폴더를 재사용합니다.
- 문제별 Main.java를 한 번에 하나씩 컴파일하거나 제출합니다. 전체 폴더를 한 프로젝트로 동시에 컴파일하지 않습니다. 각 문제 폴더에는 풀이 파일 하나만 자동 업로드합니다.
- 코드트리 [Trail], [Chapter], [Lesson], 백준 [Step] 및 실제 문제 난이도 [Level]를 기록합니다. 확인되지 않은 값은 비워 둡니다.

백준 단계표(사용자 학습 화면에서 확인한 1~16단계):

| 단계 | 폴더 | 주제 |
| --- | --- | --- |
| 01 | step-01-io-arithmetic | 입출력과 사칙연산 |
| 02 | step-02-conditionals | 조건문 |
| 03 | step-03-loops | 반복문 |
| 04 | step-04-1d-array | 1차원 배열 |
| 05 | step-05-strings | 문자열 |
| 06 | step-06-2d-array | 2차원 배열 |
| 07 | step-07-practice-1 | 연습 1 |
| 08 | step-08-practice-2 | 연습 2 |
| 09 | step-09-divisors-multiples-primes | 약수, 배수와 소수 |
| 10 | step-10-rectangles-triangles | 직사각형과 삼각형 |
| 11 | step-11-time-complexity | 시간 복잡도 |
| 12 | step-12-brute-force | 브루트 포스 |
| 13 | step-13-sorting | 정렬 |
| 14 | step-14-sets-maps | 집합과 맵 |
| 15 | step-15-gcd-primality | 최대 공약수와 소수 판별 |
| 16 | step-16-stack-queue-deque-1 | 스택, 큐, 덱 1 |

17단계 이후는 실제 단계 확인 후 같은 형식으로 폴더를 추가합니다. 공식 단계 순서가 변경되면 기존 풀이를 임의로 이동하지 않습니다.

## 풀이 및 자동 업로드

1. 플랫폼별 템플릿을 문제 경로로 복사하고 실제 문제 ID, 제목, 난이도, URL, 풀이 날짜를 작성합니다.
2. 작성 중에는 `[Result]: PENDING` 상태를 유지합니다.
3. 실제 플랫폼 채점을 통과했을 때만 첫 25줄에 아래처럼 정확한 문제 ID와 AC 표시를 넣어 저장합니다.

```java
// [Problem ID]: PG_123456
// [Result]: AC
```

4. 로컬 자동 업로드 프로그램이 켜져 있으면 60초 주기로 새 파일을 검사하고 마지막 수정 후 최소 10초가 지난 파일만 처리합니다. 허용 경로/확장자·메타데이터·중복 ID·민감정보 패턴·Git 상태를 확인합니다.
5. 새 문제 파일 하나만 커밋하며, 원격과 로컬 HEAD가 같은 main 브랜치일 때에만 정상 Push합니다. 이미 커밋된 파일의 수정, 수동 스테이징 파일, 설치 전에 존재한 미변경 파일은 자동 처리하지 않습니다.
6. Notion은 GitHub에 실제 올라간 파일과 메타데이터를 기준으로 예약 동기화 또는 요청 시 동기화합니다. 채점·소요 시간·풀이 방식 등 미확인 값은 추정하지 않습니다.

자동 업로드가 정답을 판정하는 것은 아닙니다. AC 표시는 사용자가 실제 채점 통과를 확인했다는 뜻입니다. 공개 저장소에는 본인이 작성한 코드만 올리고 개인정보·인증키·문제 전문·유료 해설을 넣지 마세요. 민감정보 패턴 검사에 모든 비밀값이 걸리는 것은 아닙니다.

## 커밋 규칙

- 신규 문제 1개 = 커밋 1개: `solve(pg): lv1 PG_123456 [cote-auto]`
- 수동 개선: `refactor(pg): PG_123456 improve solution`
- 관리: `notes: ...`, `templates: ...`, `docs: ...`, `chore: ...`

## 학습 자료

- notes/patterns.md: 재사용 패턴
- notes/mistakes.md: 실수 원인 및 방지 규칙
- notes/checklist.md: 제출 전 점검
- notes/templates-changelog.md: 템플릿 변경 기록
- templates/: 기존 템플릿과 플랫폼별 신규 템플릿

중복 기준: 플랫폼 + 언어 + 문제 ID. 동일 문제를 같은 언어로 다시 풀면 기존 기록을 갱신합니다. 기존 풀이를 수정할 때는 직접 검토 후 커밋합니다.
