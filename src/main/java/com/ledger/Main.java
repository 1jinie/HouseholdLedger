package com.ledger;

import java.util.InputMismatchException;
import java.util.Scanner;

import com.ledger.service.LedgerService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LedgerService ledgerService = new LedgerService();
        
        while (true) {
            System.out.println("========== 가계부 프로그램 ==========");
            System.out.println("1. 거래 내역 등록");
            System.out.println("2. 거래 내역 조회");
            System.out.println("3. 거래 내역 수정");
            System.out.println("4. 거래 내역 삭제");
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