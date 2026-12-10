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
- 거래 내역 검색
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
- [ ] 거래 내역 관리 기능 구현
- [ ] 통계 기능 구현
- [ ] CSV 파일 입출력 구현
- [ ] JUnit 테스트 작성