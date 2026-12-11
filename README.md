# 가계부 프로그램 (Household Ledger)
## 1. 프로젝트 소개
Java를 활용하여 개발하는 콘솔 기반의 가계부 프로그램입니다.

수입과 지출 내역을 관리하고, 거래 내역을 바탕으로 다양한 통계 정보를 제공합니다.

## 2. 개발 환경
- Language: Java 21
- Build Tool: Maven
- IDE: Visual Studio Code
- Test: JUnit 5

## 3. 주요 기능
- 수입 등록
- 지출 등록
- 전체 거래 내역 조회
- 거래 내역 수정
- 거래 내역 삭제
- 전체 수입 및 지출 통계
- 월별 통계
- CSV 파일 저장 및 불러오기

## 4. 프로젝트 구조
```
household-ledger/
├── pom.xml
├── data/
└── src/
    ├── main/
    │   └── java/
    │       └── com/
    │           └── ledger/
    │               ├── Main.java
    │               ├── model/                              (거래 데이터 관련 클래스)
    │               │   ├── Category.java
    │               │   ├── Transaction.java
    │               │   └── TransactionType.java
    │               ├── repository/                         (데이터 저장 및 불러오기)
    │               │   └── TransactionRepository.java
    │               ├── service/                            (거래 관리 및 통계 로직)
    │               │   ├── LedgerService.java
    │               │   └── StatisticsService.java
    │               └── util/                               (입력 검증 및 공통 유틸리티)
    │                   └── InputUtil.java
    └── test/
        └── java/
            └── com/
                └── ledger/
```

## 5. 개발 진행 상황
- [x] Maven 프로젝트 생성
- [x] GitHub 저장소 연결
- [x] 기본 모델 클래스 구현
- [x] 거래 내역 관리 기능 구현
- [ ] 통계 기능 구현
- [ ] CSV 파일 입출력 구현
- [ ] JUnit 테스트 작성

## 6. Troubleshooting
### A. 금액에 음수 입력 시 IllegalArgumentException 발생 시 프로그램이 종료되는 문제
- a) 문제
    - 금액 입력 시 음수를 입력하면 `Transaction`에서 `IllegalArgumentException`발생
    - 예외 메세지는 출력되나 금액을 재입력받지 않고 프로그램 종료됨
- b) 원인
    - 금액 입력 담당 while문의 `try-catch`블록 밖에서 `Transaction`객체를 생성중이었음
    - 객체 생성 과정 발생한 `IllegalArgumentException`이 반복문에서 처리되지 못함
- c) 수정
    - `Transaction`생성 코드를 금액 입력 반복문의 `try`블록 내부로 이동
    - 금액 유효성 검증은 `Transaction.java`에서 담당하고 예외 처리는 `LedgerService.java`에서 담당하도록 역할 분담
- d) 결과
    - 금액이 유효하지 않으면 오류 메세지 출력하고 재입력 요청
    - 유효한 금액 입력 시 정상적으로 거래 등록
    - 예외 발생 시에도 프로그램 종료되지 않고 안정적 동작
### B. 금액 검증 실패 시 거래 ID 건너뛰는 문제
- a) 문제
    - 정상적으로 거래 등록 후 금액 검증하면 거래 ID 증가
    - 1번 거래 등록 -> 금액 검증 실패 -> 3번 거래로 등록됨
- b) 원인
    - `Transaction.java`생성자에서 금액 검증보다 ID 먼저 할당
    - `this.id = nextId++` 실행 후 금액 검증에 실패하며 객체 생성은 중단되지만 static 변수인 `nextId`는 이미 증가 상태로 존재
- c) 수정
    - 생성자 내부의 실행 순서를 변경(금액 검증 -> ID 할당)
- d) 결과
    - 금액 검증 실패해도 `nextId` 증가 x
    - 정상 생성된 거래에만 ID 순차적 부여