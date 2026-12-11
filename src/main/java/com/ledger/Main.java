package com.ledger;

import java.time.LocalDate;
import java.time.YearMonth;
import java.util.InputMismatchException;
import java.util.Scanner;

import com.ledger.service.LedgerService;
import com.ledger.service.StatisticsService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LedgerService ledgerService = new LedgerService();
        StatisticsService statisticsService = new StatisticsService(ledgerService.geTransactions());
        
        while (true) {
            System.out.println("========== 가계부 프로그램 ==========");
            System.out.println("1. 거래 내역 등록");
            System.out.println("2. 거래 내역 조회");
            System.out.println("3. 거래 내역 수정");
            System.out.println("4. 거래 내역 삭제");
            System.out.println("5. 전체 통계 확인");
            System.out.println("6. 월별 통계 확인");
            System.out.println("0. 프로그램 종료");
            System.out.println("=====================================");
            System.out.println();
            System.out.print("메뉴를 선택하세요: ");
            try{
                int selectMenu = sc.nextInt();
                System.out.println();
                switch (selectMenu) {
                    case 0:
                        System.out.println("프로그램을 종료합니다.");
                        return;
                    case 1:
                        ledgerService.addTransaction(sc);
                        break;
                    case 2:
                        ledgerService.getAllTransactions();
                        break;
                    case 3:
                        ledgerService.updateTransaction(sc);
                        break;
                    case 4:
                        ledgerService.deleteTransaction(sc);
                        break;
                    case 5:
                        System.out.printf("전체 수입: %,d원\n", statisticsService.getTotalIncome());
                        System.out.printf("전체 지출: %,d원\n", statisticsService.getTotalExpense());
                        System.out.printf("현재 잔액: %,d원\n", statisticsService.getBalance());
                        System.out.println();
                        break;
                    case 6:
                        while (true) {
                            try {
                                System.out.print("확인할 연도를 입력해주세요: ");
                                int year = sc.nextInt();
                                System.out.println();
                                System.out.print("확인할 월을 입력해주세요(1 ~ 12): ");
                                int month = sc.nextInt();
                                System.out.println();
                                if(month > 12){
                                    System.out.println("1 ~ 12 사이의 수를 입력해주세요.");
                                    System.out.println();
                                    continue;
                                }
                                if(year > LocalDate.now().getYear() || (year <= LocalDate.now().getYear()) && month > LocalDate.now().getMonthValue()){
                                    System.out.println("미래로 갈 수는 없습니다.");
                                    System.out.println();
                                    continue;
                                }
                                System.out.printf("월별 수입: %,d원\n", statisticsService.getMonthlyIncome(year, month));
                                System.out.printf("월별 지출: %,d원\n", statisticsService.getTotalExpense());
                                System.out.printf("월별 잔액: %,d원\n", statisticsService.getBalance());
                                System.out.println();
                                break;
                            } catch (InputMismatchException e) {
                                System.out.println("숫자를 입력해주세요.");
                                sc.next();
                                System.out.println();
                                continue;
                            }
                        }
                        break;
                    default:
                        System.out.println("메뉴에 맞는 번호를 입력해주세요.");
                        System.out.println();
                        continue;
                }
            } catch(InputMismatchException e){
                System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
                System.out.println();
                sc.next();
                continue;
            }
            continue;
        }
    }
}