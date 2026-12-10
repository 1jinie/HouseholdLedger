package com.ledger.service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.ledger.model.Category;
import com.ledger.model.Transaction;
import com.ledger.model.TransactionType;

public class LedgerService {
    private List<Transaction> transactions = new ArrayList<>();
    TransactionType type;
    Category category;
    String description;
    long amount;

    // ID로 거래찾기
    public Transaction findById(int id){
        for(Transaction transaction : transactions){
            if(id == transaction.getId()){
                return transaction;
            }
        }
        System.out.println("해당하는 ID가 없습니다.");
        return null;
    }

    // 거래 내역 조회
    public void getAllTransactions() {
        for(Transaction transaction : transactions){
            System.out.printf("%d번 항목: (%s) [%s] - %s %,d원, %s\n", transaction.getId(), transaction.getType().getName(), transaction.getCategory().getName(), 
            transaction.getDescription(), transaction.getAmount(), transaction.getDate());
        }
        System.out.println();
    }

    // 거래 내역 등록
    public void addTransaction(Scanner sc) {
        // 거래 유형 선택
        while (true) {
            try {
                System.out.print("거래 유형을 선택하세요(1:수입, 2:지출): ");
                int selectedType = sc.nextInt();
                switch (selectedType) {
                    case 1:
                        type = TransactionType.INCOME;
                        break;
                    case 2:
                        type = TransactionType.EXPENSE;
                        break;
                    default:
                        System.out.println("잘못된 번호입니다. 1, 2 중에서 선택해주세요.");
                        System.out.println();
                        continue;
                }
                System.out.println();
                break;
            } catch (InputMismatchException e) {
                System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
                System.out.println();
                sc.next();
                continue;
            }
        }
        // 카테고리 선택
        while (true) {
            try {
                System.out.print("카테고리를 입력해주세요(1: 급여, 2: 식비, 3: 교통비, 4: 쇼핑, 5: 문화생활, 6: 의료비, 7:고정비, 8: 취미, 9: 공부, 10: 경조사, 0: 기타): ");
                int selectedCategory = sc.nextInt();
                switch (selectedCategory) {
                    case 1:
                        category = Category.SALARY;
                        break;
                    case 2:
                        category = Category.FOOD;
                        break;
                    case 3:
                        category = Category.TRANSPORT;
                        break;
                    case 4:
                        category = Category.SHOPPING;
                        break;
                    case 5:
                        category = Category.CULTURE;
                        break;
                    case 6:
                        category = Category.MEDICAL;
                        break;
                    case 7:
                        category = Category.FIXED;
                        break;
                    case 8:
                        category = Category.HOBBY;
                        break;
                    case 9:
                        category = Category.STUDY;
                        break;
                    case 10:
                        category = Category.CELEBRATION;
                        break;
                    case 0:
                        category = Category.ETC;
                        break;
                    default:
                        System.out.println("잘못된 번호입니다. 확인 후 다시 입력해주세요.");
                        System.out.println();
                        continue;
                }
                System.out.println();
                break;
            } catch (InputMismatchException e) {
                System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
                System.out.println();
                sc.next();
                continue;
            }
        }
        // 내용 입력
        System.out.print("내용을 입력하세요: ");
        description = sc.next();
        System.out.println();
        // 금액 입력
        while (true) {
            try {
                System.out.print("금액을 입력하세요: ");
                amount = sc.nextLong();
                System.out.println();
                break;
            } catch (InputMismatchException e) {
                System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
                System.out.println();
                sc.next();
                continue;
            }
        }
        transactions.add(new Transaction(type, category, description, amount, LocalDate.now()));
    }
}
