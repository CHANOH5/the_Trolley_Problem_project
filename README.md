# 윤리 딜레마 투표 서비스 MVP

Spring Boot + MySQL 기반의 선택형 윤리/취향 딜레마 투표 서비스입니다.

## 주요 기능
- 성별/연령대 선택 후 투표 (HttpSession 기반)
- 투표 후 결과 공개 (전체 + 내 성별/연령대)
- 표본수 n < 20이면 퍼센트 숨김
- 중복 투표 방지 (sessionId + questionId 유니크)
- IP 해시 저장 (원본 IP 미저장)
- 질문 20개 자동 시드

## 로컬 실행 (Docker Compose)
```bash
docker compose up -d
```
브라우저에서 `http://localhost:8080` 접속

## 환경변수
앱 컨테이너 또는 로컬 실행 시 다음 환경변수를 사용할 수 있습니다.

- `DB_HOST` (기본: `localhost`)
- `DB_PORT` (기본: `3306`)
- `DB_NAME` (기본: `trolley`)
- `DB_USER` (기본: `app`)
- `DB_PASSWORD` (기본: `app`)

## 로컬 개발 실행 (선택)
MySQL이 먼저 떠 있어야 합니다.

```bash
./gradlew bootRun
```

## 주요 엔드포인트
- `GET /` 홈
- `GET /onboarding` 성별/연령대 선택
- `POST /api/onboarding` 세션 저장
- `POST /api/onboarding/reset` 세션 초기화
- `GET /q/{id}` 문항 상세
- `POST /api/q/{id}/vote` 투표
- `GET /api/q/{id}/result` 결과
- `GET /api/questions` 문항 목록
- `GET /api/progress` 진행도

## DB 마이그레이션
Flyway로 초기 스키마 및 시드를 자동 적용합니다.

`src/main/resources/db/migration/V1__init.sql`  
`src/main/resources/db/migration/V2__seed_questions.sql`
