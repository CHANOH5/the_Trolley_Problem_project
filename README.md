# 윤리 딜레마 선택 웹앱

## **프로젝트 개요**
윤리적 딜레마 문항을 A/B로 선택하고, 전체/내 성별·연령대 기준의 통계를 확인하는 웹앱입니다. 구현은 Spring Boot + MySQL을 기반으로 하며, 프런트는 정적 HTML에서 API를 호출하는 구조입니다.

검증 체크리스트
- [ ] `GET /` 접속 시 `index.html`이 표시된다.
- [ ] `GET /onboarding`에서 성별/연령대 선택 페이지가 표시된다.

## **핵심 기능**
- 윤리 딜레마 문항 A/B 선택
- 진행도(투표 수/전체 문항 수) 표시
- 결과 통계 제공: 전체 + 내 성별/연령대
- 중복 투표 방지: `sessionId + questionId` 유니크
- 결과 접근 제어: 투표 후 결과 조회 가능, 전체 요약은 전 문항 완료 후 가능
- 요청 속도 제한(POST 요청에 rate limit 적용)

검증 체크리스트
- [ ] 동일 문항에 2회 투표 시 `DUPLICATE_VOTE`가 반환된다.
- [ ] 미투표 상태에서 `GET /api/q/{id}/result` 호출 시 403이 반환된다.
- [ ] `POST /api/**` 연속 호출 시 429가 반환된다.

## **기술 스택**
| 구분 | 기술 | 선택 이유(코드 기준) |
| --- | --- | --- |
| Backend | Spring Boot 3.2.6 | REST API 및 MVC 라우팅 구현에 사용됨 (`@RestController`, `@Controller`) |
| ORM | Spring Data JPA | 엔티티/리포지토리로 DB 접근 (`Question`, `VoteEvent`, `VoteAggregate`) |
| Validation | Bean Validation | 요청 DTO 검증 (`@NotBlank`) |
| DB | MySQL 8.0 | Docker Compose 기본 DB 이미지로 사용됨 |
| Migration | Flyway | `db/migration` 스크립트로 스키마/시드 관리 |
| Build | Gradle | `build.gradle` 기반 빌드/실행 |
| Container | Docker / Docker Compose | 로컬 MySQL 및 앱 실행 환경 제공 |

검증 체크리스트
- [ ] `build.gradle`에서 Spring Boot/JPA/Flyway 의존성이 확인된다.
- [ ] `docker-compose.yml`에서 MySQL 8.0 이미지가 사용된다.

## **디렉토리 구조**
| 경로 | 설명 |
| --- | --- |
| `src/main/java/.../domain` | JPA 엔티티 및 enum |
| `src/main/java/.../service` | 비즈니스 로직, 세션 유틸 |
| `src/main/java/.../web` | API/페이지 컨트롤러 및 인터셉터 |
| `src/main/resources/static` | 정적 HTML/CSS/JS |
| `src/main/resources/db/migration` | Flyway 마이그레이션/시드 |
| `docker-compose.yml` | 로컬 DB 및 앱 컨테이너 실행 |
| `Dockerfile` | 앱 컨테이너 빌드 |

검증 체크리스트
- [ ] `src/main/resources/static/index.html`에서 API 호출이 확인된다.
- [ ] `src/main/resources/db/migration`에 `V1__*.sql`이 존재한다.

## **환경 변수**
`application.yml`에서 아래 환경 변수를 사용합니다.

| 변수 | 기본값 | 설명 |
| --- | --- | --- |
| `DB_HOST` | `localhost` | MySQL 호스트 |
| `DB_PORT` | `3306` | MySQL 포트 |
| `DB_NAME` | `trolley` | 데이터베이스명 |
| `DB_USER` | `app` | DB 유저 |
| `DB_PASSWORD` | `app` | DB 비밀번호 |

검증 체크리스트
- [ ] `src/main/resources/application.yml`에 위 환경변수가 정의되어 있다.

## **로컬 실행 (Gradle)**
사전 조건: Java 17, MySQL 실행 중

1. MySQL이 실행 중인지 확인
2. 프로젝트 루트에서 아래 실행

```bash
./gradlew bootRun
```

기본 포트: `http://localhost:8080`

검증 체크리스트
- [ ] `GET /` 접속 시 페이지가 뜬다.
- [ ] 콘솔에서 Flyway 마이그레이션 로그가 확인된다.

## **Docker Compose 실행**
`docker-compose.yml` 기준으로 앱과 MySQL을 함께 실행합니다.

```bash
docker compose up -d
```

- 앱: `http://localhost:8084`
- MySQL: `localhost:3307`

검증 체크리스트
- [ ] `docker compose ps`에서 `trolley-app`, `trolley-mysql`이 정상 상태다.
- [ ] `http://localhost:8084` 접속이 된다.

## **문서 위치**
- `docs/architecture.md` 아키텍처/모듈/흐름
- `docs/api.md` API 명세
- `docs/db.md` DB 스키마/마이그레이션

검증 체크리스트
- [ ] `docs/` 폴더에 3개 문서가 존재한다.
