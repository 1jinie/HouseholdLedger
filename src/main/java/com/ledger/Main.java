package com.ledger;

import java.time.LocalDate;

import com.ledger.model.Category;
import com.ledger.model.Transaction;
import com.ledger.model.TransactionType;

public class Main {
    public static void main(String[] args) {
        Transaction tr1 = new Transaction(TransactionType.INCOME, Category.SALARY, "월급", 3000000, LocalDate.now());
        Transaction tr2 = new Transaction(TransactionType.EXPENSE, Category.FOOD, "맥도날드", 12000, LocalDate.now());
        System.out.println(tr1);
        System.out.println(tr2);
    }
}