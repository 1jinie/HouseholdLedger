package com.ledger.service;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

import com.ledger.model.Category;
import com.ledger.model.Transaction;
import com.ledger.model.TransactionType;

public class LedgerService {
    private List<Transaction> transactions = new ArrayList<>();

    // 거래 삭제
    public void deleteTransaction(Scanner sc) {
        if (transactions.isEmpty()) {
            System.out.println("거래 내역이 없습니다.");
            System.out.println();
            return;
        }
        Transaction tr = findById(sc);
        if (tr == null)
            return;
        transactions.remove(tr);
        System.out.println("삭제되었습니다.");
        System.out.println();
    }

    // 거래 수정
    public void updateTransaction(Scanner sc) {
        if (transactions.isEmpty()) {
            System.out.println("거래 내역이 없습니다.");
            System.out.println();
            return;
        }
        Transaction tr = findById(sc);
        if (tr == null)
            return;
        while (true) {
            try {
                System.out.println("1: 거래 유형, 2: 카테고리, 3: 내용, 4: 금액, 5: 날짜");
                System.out.print("수정할 항목을 선택해주세요: ");
                int selected = sc.nextInt();
                switch (selected) {
                    case 1:
                        if (tr.getType() == TransactionType.EXPENSE) {
                            tr.setType(TransactionType.INCOME);
                        } else {
                            tr.setType(TransactionType.EXPENSE);
                        }
                        System.out.println("수정되었습니다.");
                        System.out.println();
                        break;
                    case 2:
                        while (true) {
                            try {
                                System.out.println();
                                System.out.print(
                                        "카테고리를 입력해주세요(1: 급여, 2: 식비, 3: 교통비, 4: 쇼핑, 5: 문화생활, 6: 의료비, 7:고정비, 8: 취미, 9: 공부, 10: 경조사, 0: 기타): ");
                                int selectedCategory = sc.nextInt();
                                System.out.println();
                                switch (selectedCategory) {
                                    case 1 -> tr.setCategory(Category.SALARY);
                                    case 2 -> tr.setCategory(Category.FOOD);
                                    case 3 -> tr.setCategory(Category.TRANSPORT);
                                    case 4 -> tr.setCategory(Category.SHOPPING);
                                    case 5 -> tr.setCategory(Category.CULTURE);
                                    case 6 -> tr.setCategory(Category.MEDICAL);
                                    case 7 -> tr.setCategory(Category.FIXED);
                                    case 8 -> tr.setCategory(Category.HOBBY);
                                    case 9 -> tr.setCategory(Category.STUDY);
                                    case 10 -> tr.setCategory(Category.CELEBRATION);
                                    case 0 -> tr.setCategory(Category.ETC);
                                    default -> {
                                        System.out.println("잘못된 번호입니다. 확인 후 다시 입력해주세요.");
                                        System.out.println();
                                        continue;
                                    }
                                }
                                System.out.println("수정되었습니다.");
                                System.out.println();
                                break;
                            } catch (InputMismatchException e) {
                                System.out.println("잘못 입력하셨습니다. 확인 후 다시 입력해주세요.");
                                System.out.println();
                                sc.next();
                                continue;
                            }
                        }
                        break;
                    case 3:
                        System.out.println();
                        System.out.print("수정할 내용을 입력하세요: ");
                        sc.next();
                        tr.setDescription(sc.nextLine());
                        System.out.println();
                        System.out.println("수정되었습니다.");
                        System.out.println();
                        break;
                    case 4:
                        while (true) {
                            try {
                                System.out.println();
                                System.out.print("수정할 금액을 입력하세요: ");
                                tr.setAmount(sc.nextLong());
                                System.out.println();
                                System.out.println("수정되었습니다.");
                                System.out.println();
                                break;
                            } catch (InputMismatchException e) {
                                System.out.println("잘못 입력하셨습니다. 확인 후 다시 입력해주세요.");
                                System.out.println();
                                continue;
                            } catch (IllegalArgumentException e){
                                System.out.println(e.getMessage());
                                System.out.println();
                                continue;
                            }
                        }
                        break;
                    case 5:
                        while (true) {
                            try {
                                System.out.println();
                                System.out.print("날짜를 xxxx-xx-xx 형식으로 입력해주세요: ");
                                tr.setDate(LocalDate.parse(sc.next()));
                                System.out.println();
                                System.out.println("수정되었습니다.");
                                System.out.println();
                                break;
                            } catch (DateTimeParseException e) {
                                System.out.println("잘못 입력하셨습니다. 확인 후 다시 입력해주세요.");
                                System.out.println();
                                continue;
                            }
                        }
                        break;
                    default:
                        System.out.println("번호를 확인하고 다시 입력해 주세요.");
                        System.out.println();
                        continue;
                }
                break;
            } catch (InputMismatchException e) {
                System.out.println("잘못 입력하셨습니다. 다시 입력해 주세요.");
                System.out.println();
                sc.next();
                continue;
            }
        }
    }

    // ID로 거래찾기
    public Transaction findById(Scanner sc) {
        while (true) {
            try {
                System.out.print("선택할 항목의 ID를 입력하세요: ");
                int id = sc.nextInt();
                System.out.println();
                for (Transaction transaction : transactions) {
                    if (id == transaction.getId()) {
                        return transaction;
                    }
                }
            } catch (InputMismatchException e) {
                System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
                System.out.println();
                sc.next();
                continue;
            }
            System.out.println("해당하는 ID가 없습니다.");
            System.out.println();
            return null;
        }
    }

    // 거래 내역 조회
    public void getAllTransactions() {
        if (transactions.isEmpty()) {
            System.out.println("거래 내역이 없습니다.");
            System.out.println();
            return;
        }
        for (Transaction transaction : transactions) {
            System.out.printf("%d번 항목: (%s) [%s] - %s %,d원 %s\n", transaction.getId(), transaction.getType().getName(),
                    transaction.getCategory().getName(),
                    transaction.getDescription(), transaction.getAmount(), transaction.getDate());
        }
        System.out.println();
    }

    // 거래 내역 등록
    public void addTransaction(Scanner sc) {
        TransactionType type;
        Category category;
        String description;
        long amount;

        // 거래 유형 선택
        while (true) {
            try {
                System.out.print("거래 유형을 선택하세요(1:수입, 2:지출): ");
                int selectedType = sc.nextInt();
                type = switch (selectedType) {
                    case 1 -> TransactionType.INCOME;
                    case 2 -> TransactionType.EXPENSE;
                    default -> null;
                };
                if (type == null) {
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
                System.out.print(
                        "카테고리를 입력해주세요(1: 급여, 2: 식비, 3: 교통비, 4: 쇼핑, 5: 문화생활, 6: 의료비, 7:고정비, 8: 취미, 9: 공부, 10: 경조사, 0: 기타): ");
                int selectedCategory = sc.nextInt();
                category = switch (selectedCategory) {
                    case 1 -> Category.SALARY;
                    case 2 -> Category.FOOD;
                    case 3 -> Category.TRANSPORT;
                    case 4 -> Category.SHOPPING;
                    case 5 -> Category.CULTURE;
                    case 6 -> Category.MEDICAL;
                    case 7 -> Category.FIXED;
                    case 8 -> Category.HOBBY;
                    case 9 -> Category.STUDY;
                    case 10 -> Category.CELEBRATION;
                    case 0 -> Category.ETC;
                    default -> null;
                };
                if (category == null) {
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
        sc.nextLine();
        description = sc.nextLine();
        System.out.println();
        // 금액 입력
        while (true) {
            try {
                System.out.print("금액을 입력하세요: ");
                amount = sc.nextLong();
                transactions.add(new Transaction(type, category, description, amount, LocalDate.now()));
                System.out.println();
                break;
            } catch (InputMismatchException e) {
                System.out.println("잘못 입력하셨습니다. 다시 입력해주세요.");
                System.out.println();
                sc.next();
                continue;
            } catch (IllegalArgumentException e){
                System.out.println(e.getMessage());
                System.out.println();
                continue;
            }
        }
    }

    // StatisticsService에서 사용 위한 Getter
    public List<Transaction> geTransactions(){
        return transactions;
    }
}