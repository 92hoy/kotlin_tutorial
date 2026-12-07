# Kotlin Tutorial

> 🌐 **웹에서 바로 체험하기 (GitHub Pages):** https://92hoy.github.io/kotlin_tutorial/

Java 안드로이드 개발자가 **Kotlin 핵심 기초**를 직접 만져보며 익힐 수 있도록 정리한 Jetpack Compose 실습 앱입니다.

불필요한 고급 데모와 부가 예제(메모 앱, Room/Hilt/Retrofit 등)를 덜어내고, 실무에서 가장 자주 쓰는 **7가지 핵심 문법**과 **Java vs Kotlin 비교 툴팁**에 집중하도록 개편했습니다.

## 핵심 기능

1. **카테고리별 홈 화면 (`전체` / `기초 문법` / `함수형` / `상태·비동기`)**
   - 불필요한 중간 단계를 없애고, 카드를 누르면 바로 인터랙티브 실습 화면으로 진입합니다.
2. **Java 비교 툴팁 (`JavaCompareChip`)**
   - 홈 헤더, 각 실습 화면 상단, 개별 실습 항목 옆의 **Java 비교** 버튼을 누르면 짧은 팝오버 툴팁으로 Java 안드로이드와의 기능·코드 차이를 바로 확인할 수 있습니다.
3. **라이트 / 다크 테마 & 공통 템플릿**
   - `KotlinTutorialTheme`과 `PracticeScaffold`, `PracticeCard`, `CodeSnippet` 공통 컴포넌트로 일관된 UI/UX를 제공합니다.

## 다루는 핵심 7가지

| 카테고리 | 항목 | 핵심 키워드 |
|---|---|---|
| 기초 문법 | Null 안전성 | `String?`, `?.`, `?:`, `?.let`, `!!` |
| 기초 문법 | Data Class | `data class`, `copy()`, 구조 분해, `==` vs `===` |
| 함수형 | 컬렉션 연산 | `filter`, `map`, `groupBy` |
| 함수형 | 확장 함수 | `String.isEmail()`, `Int.toWon()`, `String?.orDash()` |
| 함수형 | 스코프 함수 | `let`, `apply`, `run`, `also`, `with` |
| 상태·비동기 | Sealed 상태 & when | `sealed interface`, `data object`, 스마트 캐스트 |
| 상태·비동기 | 코루틴 기초 | `suspend`, `launch`, `async / await`, `Job.cancel()` |

## 디렉토리 구조

```
app/src/main/java/com/example/kotlintutorial
├─ MainActivity.kt               진입점 (Edge-to-Edge + KotlinTutorialTheme)
└─ ui/
   ├─ theme/                     Color, Typography, Light/Dark 테마
   ├─ components/                PracticeScaffold, PracticeCard, JavaCompareTooltip, CodeSnippet
   ├─ model/                     Lesson 모델 및 핵심 7개 레지스트리 (Lessons.kt)
   ├─ home/                      카테고리 필터 + 카드 목록 홈 화면
   ├─ navigation/                홈 → 실습 2단계 Navigation
   └─ practice/                  7개 인터랙티브 실습 화면 + 순수 함수
```

## 실행 방법

1. Android Studio에서 프로젝트를 열거나 터미널에서 빌드합니다.
2. Gradle 명령어:
   ```bash
   gradle :app:assembleDebug
   gradle :app:testDebugUnitTest
   ```
