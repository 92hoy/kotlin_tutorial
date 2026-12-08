# Roadmap

## 브랜치 규칙
- `main`: 항상 실행 가능한 안정 버전
- `develop`: 개발 통합
- `feature/kotlin-catalog`: 기능 작업. 끝나면 develop → main 순서로 머지

## 커밋 규칙
`feat:`, `fix:`, `docs:`, `refactor:`, `test:`, `chore:`, `ci:` 접두어를 쓰고, 메시지는 한국어로 짧게 씀. 한 커밋에는 한 가지 변경만 담음.

## v1 (완료)
- [x] 메모 앱 뼈대 (Room, Retrofit, Hilt)
- [x] Kotlin 기능 데모 12개와 카탈로그 홈
- [x] 난이도별 홈, 기능 상세, 앱 구조 화면

## v2.0 개편 (완료)
- [x] 데모와 메모 앱, Room/Hilt/Retrofit 정리하고 핵심 7개로 축소
- [x] 디자인 시스템 (`KotlinTutorialTheme` 라이트/다크, 타이포그래피, 코드 하이라이트)
- [x] 공통 실습 틀 (`PracticeScaffold`, `PracticeCard`, `ResultRow`)
- [x] Java 비교 팝오버 (`JavaCompareChip`)
- [x] 하단 3탭 (실습, 단계 비교, Java→Kt)
- [x] 웹 버전 (GitHub Pages)과 Cloudflare Worker (WAF 5개, Rate Limiting 1개)

## v2.1 정리 (완료)
- [x] 웹 성능 탭 수치를 예시 값으로 명시하고, 병렬 비교를 같은 조건으로 수정
- [x] 앱 푸터, 웹 상단·푸터, README에 AI 도구(Claude, Gemini) 활용 표시
- [x] 실습 화면과 색상 파일에 KDoc 주석 보강
- [x] CI에 단위 테스트 추가
- [x] README를 실제 앱 구성에 맞게 재작성

## 보류
- [ ] 이력서용 아키텍처 (ViewModel + StateFlow) 실습 추가 여부 결정
