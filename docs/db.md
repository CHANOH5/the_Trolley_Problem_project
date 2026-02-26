# DB 문서

## **MySQL 구성**
| 항목 | 값 |
| --- | --- |
| 기본 DB명 | `trolley` |
| 기본 유저 | `app` |
| 기본 비밀번호 | `app` |
| 기본 접속 URL | `jdbc:mysql://${DB_HOST:localhost}:${DB_PORT:3306}/${DB_NAME:trolley}?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC` |
| Docker Compose 포트 | `3307:3306` |

검증 체크리스트
- [ ] `application.yml`에서 JDBC URL을 확인한다.
- [ ] `docker-compose.yml`에서 포트 매핑을 확인한다.

## **테이블 목록**
| 테이블 | 목적 |
| --- | --- |
| `question` | 문항 저장 |
| `vote_event` | 개별 투표 이벤트 저장 |
| `vote_aggregate` | 집계 결과 저장 |

검증 체크리스트
- [ ] `V1__init.sql`에 3개 테이블이 정의되어 있다.

## **테이블 상세**

### `question`
| 컬럼 | 타입 | 제약 |
| --- | --- | --- |
| `id` | BIGINT | PK, AUTO_INCREMENT |
| `title` | VARCHAR(200) | NOT NULL, UNIQUE |
| `option_a` | VARCHAR(300) | NOT NULL |
| `option_b` | VARCHAR(300) | NOT NULL |
| `created_at` | TIMESTAMP | NOT NULL, DEFAULT CURRENT_TIMESTAMP |

인덱스
- `uk_question_title` (UNIQUE)

검증 체크리스트
- [ ] `V1__init.sql`에 `question` 정의가 있다.

### `vote_event`
| 컬럼 | 타입 | 제약 |
| --- | --- | --- |
| `id` | BIGINT | PK, AUTO_INCREMENT |
| `question_id` | BIGINT | FK → `question.id` |
| `session_id` | VARCHAR(100) | NOT NULL |
| `gender` | VARCHAR(10) | NOT NULL |
| `age_group` | VARCHAR(10) | NOT NULL |
| `choice` | VARCHAR(2) | NOT NULL |
| `ip_hash` | VARCHAR(64) | NOT NULL |
| `created_at` | TIMESTAMP | NOT NULL, DEFAULT CURRENT_TIMESTAMP |

인덱스/제약
- `uk_vote_event_question_session` (UNIQUE: `question_id`, `session_id`)
- `idx_vote_event_session` (INDEX: `session_id`)
- FK: `fk_vote_event_question`

검증 체크리스트
- [ ] `V1__init.sql`에서 `vote_event` 스키마를 확인한다.
- [ ] `V3__alter_vote_event_ip_hash.sql`에서 `ip_hash` 타입 변경을 확인한다.

### `vote_aggregate`
| 컬럼 | 타입 | 제약 |
| --- | --- | --- |
| `id` | BIGINT | PK, AUTO_INCREMENT |
| `question_id` | BIGINT | FK → `question.id` |
| `segment_key` | VARCHAR(50) | NOT NULL |
| `a_count` | BIGINT | NOT NULL |
| `b_count` | BIGINT | NOT NULL |
| `total_count` | BIGINT | NOT NULL |
| `updated_at` | TIMESTAMP | NOT NULL, DEFAULT CURRENT_TIMESTAMP |

인덱스/제약
- `uk_vote_aggregate_question_segment` (UNIQUE: `question_id`, `segment_key`)
- FK: `fk_vote_aggregate_question`

검증 체크리스트
- [ ] `V1__init.sql`에서 `vote_aggregate` 스키마를 확인한다.

## **관계(ER) 요약**
- `question (1) ── (N) vote_event`
- `question (1) ── (N) vote_aggregate`

검증 체크리스트
- [ ] `VoteEvent` 및 `VoteAggregate`에서 `@ManyToOne` 관계가 확인된다.

## **DDL (Flyway 기준)**
```sql
CREATE TABLE IF NOT EXISTS question (
  id BIGINT NOT NULL AUTO_INCREMENT,
  title VARCHAR(200) NOT NULL,
  option_a VARCHAR(300) NOT NULL,
  option_b VARCHAR(300) NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_question_title (title)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS vote_event (
  id BIGINT NOT NULL AUTO_INCREMENT,
  question_id BIGINT NOT NULL,
  session_id VARCHAR(100) NOT NULL,
  gender VARCHAR(10) NOT NULL,
  age_group VARCHAR(10) NOT NULL,
  choice VARCHAR(2) NOT NULL,
  ip_hash CHAR(64) NOT NULL,
  created_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_vote_event_question_session (question_id, session_id),
  KEY idx_vote_event_session (session_id),
  CONSTRAINT fk_vote_event_question FOREIGN KEY (question_id) REFERENCES question (id)
) ENGINE=InnoDB;

CREATE TABLE IF NOT EXISTS vote_aggregate (
  id BIGINT NOT NULL AUTO_INCREMENT,
  question_id BIGINT NOT NULL,
  segment_key VARCHAR(50) NOT NULL,
  a_count BIGINT NOT NULL,
  b_count BIGINT NOT NULL,
  total_count BIGINT NOT NULL,
  updated_at TIMESTAMP NOT NULL DEFAULT CURRENT_TIMESTAMP,
  PRIMARY KEY (id),
  UNIQUE KEY uk_vote_aggregate_question_segment (question_id, segment_key),
  CONSTRAINT fk_vote_aggregate_question FOREIGN KEY (question_id) REFERENCES question (id)
) ENGINE=InnoDB;
```

검증 체크리스트
- [ ] `V1__init.sql` 내용과 DDL이 동일하다.

## **초기 데이터 시드 전략**
- `V2__seed_questions.sql`에서 20개 문항을 `INSERT IGNORE`로 주입
- `V4__update_questions_to_ethical_dilemmas.sql`에서 20개 문항 내용을 업데이트

검증 체크리스트
- [ ] `V2__seed_questions.sql`에 20건 INSERT가 있다.
- [ ] `V4__update_questions_to_ethical_dilemmas.sql`에 20건 UPDATE가 있다.

## **마이그레이션 방식**
- Flyway 자동 실행
- `baseline-on-migrate: true` 설정
- 스키마는 `ddl-auto: validate`로 검증만 수행

검증 체크리스트
- [ ] `application.yml`에서 Flyway 설정이 확인된다.
- [ ] `application.yml`에서 `ddl-auto: validate`가 확인된다.

## **정합성 전략**
| 영역 | 전략 | 근거 |
| --- | --- | --- |
| 중복 투표 방지 | 유니크 키 + 사전 조회 | `uk_vote_event_question_session`, `existsByQuestionIdAndSessionId` |
| 참조 무결성 | FK 제약 | `vote_event.question_id` → `question.id` |
| 집계 정합성 | 세그먼트별 누적 집계 | `vote_aggregate` 업데이트 로직 |

검증 체크리스트
- [ ] `VoteService.vote()`에서 중복 체크가 확인된다.
- [ ] `VoteAggregate` 업데이트가 수행된다.
