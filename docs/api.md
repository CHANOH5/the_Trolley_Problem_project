# API 문서

## **개요**
모든 API는 JSON을 사용하며, 세션 기반(`HttpSession`)으로 동작합니다. 온보딩(성별/연령대) 완료 전에는 일부 API가 `ONBOARDING_REQUIRED`로 실패합니다.

검증 체크리스트
- [ ] `OnboardingController`가 세션에 성별/연령대를 저장한다.
- [ ] `SessionUtil`에서 세션 검증 로직이 확인된다.

## **에러 응답 형식**
```json
{
  "code": "BAD_REQUEST",
  "message": "요청값이 올바르지 않습니다."
}
```

검증 체크리스트
- [ ] `ApiError` DTO 구조가 위와 동일하다.
- [ ] `ApiExceptionHandler`가 JSON 에러를 반환한다.

## **에러 코드**
| HTTP | code | 발생 위치/조건 |
| --- | --- | --- |
| 400 | `BAD_REQUEST` | 요청값 검증 실패 또는 선택값 불일치 |
| 400 | `ONBOARDING_REQUIRED` | 성별/연령대 미설정 상태에서 접근 |
| 403 | `RESULT_FORBIDDEN` | 투표 전 결과 조회 시도 |
| 403 | `SUMMARY_FORBIDDEN` | 모든 문항 완료 전 전체 요약 조회 |
| 404 | `NOT_FOUND` | 문항 ID 없음 |
| 409 | `DUPLICATE_VOTE` | 동일 문항 중복 투표 |
| 429 | `RATE_LIMIT` | POST 요청 과속 |
| 500 | `HASH_ERROR` | IP 해시 처리 실패 |
| 500 | `INTERNAL_ERROR` | 알 수 없는 서버 오류 |

검증 체크리스트
- [ ] 각 코드가 실제 코드에서 정의되어 있다.
- [ ] `RateLimitInterceptor`가 429를 반환한다.

## **엔드포인트 목록**
| 메서드 | 경로 | 설명 |
| --- | --- | --- |
| POST | `/api/onboarding` | 성별/연령대 저장 |
| POST | `/api/onboarding/reset` | 성별/연령대 초기화 |
| GET | `/api/questions` | 문항 목록 |
| GET | `/api/q/{id}` | 문항 상세 |
| GET | `/api/progress` | 진행도 |
| GET | `/api/next` | 다음 문항 정보 |
| POST | `/api/q/{id}/vote` | 투표 저장 |
| GET | `/api/q/{id}/result` | 결과(전체/세그먼트) |
| GET | `/api/summary` | 전체 요약 결과 |

검증 체크리스트
- [ ] 각 경로가 Controller에 정의되어 있다.

## **요청/응답 예시**

### 1) 성별/연령대 저장
**POST** `/api/onboarding`

요청
```json
{
  "gender": "M",
  "ageGroup": "20s"
}
```

응답
- 200 OK, 본문 없음

cURL
```bash
curl -i -c cookies.txt -H "Content-Type: application/json" \
  -d '{"gender":"M","ageGroup":"20s"}' \
  http://localhost:8080/api/onboarding
```

검증 체크리스트
- [ ] `Gender` 값: `M`, `F`, `NA`
- [ ] `AgeGroup` 값: `10s`, `20s`, `30s`, `40s`, `50s`, `60plus`, `NA`

### 2) 문항 목록
**GET** `/api/questions`

응답
```json
[
  {"id": 1, "title": "직접성 책임 고착"}
]
```

cURL
```bash
curl -i -b cookies.txt http://localhost:8080/api/questions
```

검증 체크리스트
- [ ] 응답이 배열이며 `id`, `title`을 포함한다.

### 3) 문항 상세
**GET** `/api/q/{id}`

응답
```json
{
  "id": 1,
  "title": "직접성 책임 고착",
  "optionA": "...",
  "optionB": "..."
}
```

cURL
```bash
curl -i -b cookies.txt http://localhost:8080/api/q/1
```

검증 체크리스트
- [ ] `QuestionDetailResponse` 필드와 일치한다.

### 4) 진행도
**GET** `/api/progress`

응답
```json
{
  "total": 20,
  "voted": 3
}
```

cURL
```bash
curl -i -b cookies.txt http://localhost:8080/api/progress
```

검증 체크리스트
- [ ] `ProgressResponse` 필드와 일치한다.

### 5) 다음 문항
**GET** `/api/next`

응답
```json
{
  "nextId": 5,
  "index": 3,
  "total": 20,
  "done": false
}
```

cURL
```bash
curl -i -b cookies.txt http://localhost:8080/api/next
```

검증 체크리스트
- [ ] `done=true`이면 `nextId`가 `null`이다.

### 6) 투표 저장
**POST** `/api/q/{id}/vote`

요청
```json
{
  "choice": "A"
}
```

응답
- 200 OK, 본문 없음

cURL
```bash
curl -i -b cookies.txt -H "Content-Type: application/json" \
  -d '{"choice":"A"}' \
  http://localhost:8080/api/q/1/vote
```

검증 체크리스트
- [ ] `choice`는 `A` 또는 `B`만 허용된다.

### 7) 결과 조회
**GET** `/api/q/{id}/result`

응답
```json
{
  "overall": {
    "aCount": 10,
    "bCount": 5,
    "totalCount": 15,
    "aPercent": 66.7,
    "bPercent": 33.3
  },
  "segment": {
    "aCount": 2,
    "bCount": 1,
    "totalCount": 3,
    "aPercent": 66.7,
    "bPercent": 33.3
  }
}
```

cURL
```bash
curl -i -b cookies.txt http://localhost:8080/api/q/1/result
```

검증 체크리스트
- [ ] `SegmentResult` 필드(`aCount`, `bCount`, `totalCount`, `aPercent`, `bPercent`)가 모두 존재한다.

### 8) 전체 요약 결과
**GET** `/api/summary`

응답
```json
[
  {
    "id": 1,
    "title": "직접성 책임 고착",
    "overall": {"aCount": 10, "bCount": 5, "totalCount": 15, "aPercent": 66.7, "bPercent": 33.3},
    "segment": {"aCount": 2, "bCount": 1, "totalCount": 3, "aPercent": 66.7, "bPercent": 33.3}
  }
]
```

cURL
```bash
curl -i -b cookies.txt http://localhost:8080/api/summary
```

검증 체크리스트
- [ ] 전 문항 투표 완료 전에는 403이 반환된다.

### 9) 온보딩 초기화
**POST** `/api/onboarding/reset`

응답
- 200 OK, 본문 없음

cURL
```bash
curl -i -b cookies.txt -X POST http://localhost:8080/api/onboarding/reset
```

검증 체크리스트
- [ ] 호출 후 `ONBOARDING_REQUIRED`가 발생하는지 확인한다.
