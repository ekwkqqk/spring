# Spring Boot EAI REST API 예제

Spring Boot 기반 EAI(Enterprise Application Integration) 인터페이스 REST API 예제 프로젝트입니다.

## 구조

```
src/main/java/com/example/eai/
├── EaiApplication.java              # Spring Boot 진입점
├── common/                          # EAI 공통 코드
├── config/                          # EAI 설정 (시스템코드, 허용 송신시스템)
├── controller/                      # REST API 컨트롤러
├── dto/                             # EAI 공통 요청/응답 래퍼
├── dto/sample/                      # 업무 DTO 예제 (고객조회)
├── exception/                       # EAI 예외 및 전역 핸들러
├── service/                         # 업무 서비스
└── support/                         # EAI 응답 생성 유틸
```

## EAI 메시지 형식

요청/응답은 `header` + `body` 구조를 사용합니다.

| 필드 | JSON Key | 설명 |
|------|----------|------|
| 거래 ID | trnId | 요청/응답 추적용 고유 ID |
| 송신 시스템 | sndSysCd | 요청을 보낸 시스템 코드 |
| 수신 시스템 | rcvSysCd | 요청을 받는 시스템 코드 |
| 거래일자 | trnDt | yyyyMMdd |
| 거래시간 | trnTm | HHmmss |
| 서비스코드 | svcCd | I/F별 고유 코드 |
| 메시지유형 | msgTy | REQ / RES |
| 결과코드 | rstCd | 응답 전용 (0000=정상) |
| 결과메시지 | rstMsg | 응답 전용 |

## 실행 방법

```bash
mvn spring-boot:run
```

## API 예제: 고객조회

- **URL**: `POST /eai/v1/customer/inquiry`
- **서비스코드(svcCd)**: `CRM001001`

### 요청 예시

```json
{
  "header": {
    "trnId": "20250629143000000001",
    "sndSysCd": "CRM001",
    "rcvSysCd": "EAI001",
    "trnDt": "20250629",
    "trnTm": "143000",
    "svcCd": "CRM001001",
    "msgTy": "REQ"
  },
  "body": {
    "custNo": "C00001"
  }
}
```

### 정상 응답 예시

```json
{
  "header": {
    "trnId": "20250629143000000001",
    "sndSysCd": "EAI001",
    "rcvSysCd": "CRM001",
    "trnDt": "20250629",
    "trnTm": "143015",
    "svcCd": "CRM001001",
    "msgTy": "RES",
    "rstCd": "0000",
    "rstMsg": "정상 처리되었습니다."
  },
  "body": {
    "custNo": "C00001",
    "custNm": "홍길동",
    "custStatCd": "01"
  }
}
```

### curl 테스트

```bash
curl -X POST http://localhost:8080/eai/v1/customer/inquiry \
  -H "Content-Type: application/json" \
  -d @docs/sample/customer-inquiry-request.json
```

## 샘플 데이터

| custNo | custNm | custStatCd |
|--------|--------|------------|
| C00001 | 홍길동 | 01 |
| C00002 | 김영희 | 01 |
| C00003 | 이철수 | 02 |

## 테스트

```bash
mvn test
```

## 설정

`application.yml`에서 EAI 시스템 코드와 허용 송신 시스템을 설정합니다.

```yaml
eai:
  system-code: EAI001
  allowed-sender-systems:
    - CRM001
    - ERP001
```

## I/F 추가 방법

1. `dto/sample/` 하위에 업무 Request/Response DTO 생성
2. `service/` 에 업무 로직 구현
3. `controller/` 에 `@PostMapping` 엔드포인트 추가
4. `EaiResponseFactory.validateRequestHeader()` 로 공통 헤더 검증
