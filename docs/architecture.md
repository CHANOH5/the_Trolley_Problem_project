# 아키텍처 문서

## **개요**
본 문서는 현재 코드베이스에 구현된 윤리 딜레마 선택 웹앱의 아키텍처를 정리합니다. 내용은 실제 코드/설정에서 확인 가능한 범위만 기술합니다.

검증 체크리스트
- [ ] `build.gradle`과 `application.yml`에서 기술 스택이 확인된다.
- [ ] `src/main/java` 패키지 구조가 문서와 일치한다.

## **아키텍처**
| 레이어 | 구성 | 역할 |
| --- | --- | --- |
| Presentation | 정적 HTML (`static/*.html`) | API 호출, UI 렌더링 |
| Web/API | `web` 패키지 | REST API 및 페이지 라우팅 |
| Service | `service` 패키지 | 투표/집계/질문 조회 로직 |
| Persistence | `domain`, `repository` 패키지 | JPA 엔티티 및 데이터 접근 |
| DB | MySQL | 질문/투표 이벤트/집계 저장 |

검증 체크리스트
- [ ] `PageController`가 정적 HTML로 포워딩한다.
- [ ] `QuestionController`가 `/api/**` 경로를 제공한다.

## **모듈 구성**
| 패키지 | 주요 클래스 | 책임 |
| --- | --- | --- |
| `domain` | `Question`, `VoteEvent`, `VoteAggregate` | JPA 엔티티 |
| `dto` | `QuestionDetailResponse`, `ResultResponse` 등 | API 응답/요청 모델 |
| `repository` | `QuestionRepository`, `VoteEventRepository` | DB 조회/저장 |
| `service` | `QuestionService`, `VoteService`, `SessionUtil` | 비즈니스 로직 |
| `web` | `QuestionController`, `OnboardingController` | API/페이지 라우팅 |

검증 체크리스트
- [ ] 각 패키지에 표기된 대표 클래스가 존재한다.

## **API 요약**
| 메서드 | 경로 | 설명 |
| --- | --- | --- |
| GET | `/api/questions` | 문항 목록 |
| GET | `/api/q/{id}` | 문항 상세 |
| GET | `/api/progress` | 진행도 |
| GET | `/api/next` | 다음 문항 정보 |
| POST | `/api/q/{id}/vote` | 투표 저장 |
| GET | `/api/q/{id}/result` | 결과(전체/세그먼트) |
| GET | `/api/summary` | 전체 요약 결과 |
| POST | `/api/onboarding` | 성별/연령대 저장 |
| POST | `/api/onboarding/reset` | 성별/연령대 초기화 |

검증 체크리스트
- [ ] `QuestionController`와 `OnboardingController`에서 위 경로가 확인된다.

## **DB 구성**
- 스키마는 Flyway로 관리됩니다. (`src/main/resources/db/migration`)
- JPA는 `ddl-auto: validate`로 런타임 스키마 검증만 수행합니다.

검증 체크리스트
- [ ] `application.yml`에서 `spring.jpa.hibernate.ddl-auto=validate`가 확인된다.
- [ ] `db/migration/V1__init.sql`에 테이블 정의가 있다.

## **데이터 흐름**
1. 사용자가 `/onboarding`에서 성별/연령대를 선택하고 저장
2. 프런트가 `/api/progress`, `/api/next`를 호출하여 진행 상태와 다음 문항 결정
3. `/api/q/{id}`로 문항 상세 조회
4. 사용자가 A/B 투표 → `/api/q/{id}/vote` 저장
5. 결과 조회 → `/api/q/{id}/result`
6. 전 문항 완료 후 `/api/summary`로 전체 요약 조회

검증 체크리스트
- [ ] `index.html`에서 `/api/progress`, `/api/next`, `/api/q/{id}` 호출이 확인된다.
- [ ] `summary.html`에서 `/api/summary` 호출이 확인된다.

## **의사결정 포인트**
| 항목 | 구현 근거 | 비고 |
| --- | --- | --- |
| 세션 기반 온보딩 | `HttpSession`에 성별/연령대 저장 | 세션 없으면 `ONBOARDING_REQUIRED` 반환 |
| 중복 투표 방지 | `vote_event` 유니크 키 + 사전 체크 | `DUPLICATE_VOTE` 반환 |
| 통계 집계 방식 | `vote_aggregate` 사전 집계 | 전체/성별/연령/성별+연령 세그먼트 |
| 요청 속도 제한 | `RateLimitInterceptor` | POST 요청에만 적용 |
| IP 저장 방식 | `ip_hash`만 저장 | 원본 IP 미저장 |

검증 체크리스트
- [ ] `VoteService.vote()`에서 중복 체크가 확인된다.
- [ ] `VoteAggregate` 업데이트 로직이 확인된다.

## **로깅/모니터링/에러 처리**
- 에러 처리: `ApiExceptionHandler`에서 공통 JSON 에러 포맷 반환
- 레이트 리밋: 429 + `RATE_LIMIT` 코드 반환
- 별도 로깅/모니터링 설정은 코드에서 확인되지 않습니다. (알 수 없음)

검증 체크리스트
- [ ] `ApiExceptionHandler`에서 에러 응답 포맷이 확인된다.
- [ ] 로그/모니터링 관련 설정 파일이 있는지 확인했다.

## **다음 개발 할 일**
- 코드 내 `TODO`/`FIXME`는 확인되지 않았습니다. (알 수 없음)

검증 체크리스트
- [ ] 프로젝트 내 `TODO`/`FIXME`가 실제로 없는지 재확인한다.
