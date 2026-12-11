package com.ledger.service;

import java.time.YearMonth;
import java.util.List;

import com.ledger.model.Transaction;
import com.ledger.model.TransactionType;

public class StatisticsService {
    private List<Transaction> transactions;

    public StatisticsService(List<Transaction> transactions){
        this.transactions = transactions;
    }

    // 전체 수입 합계
    public long getTotalIncome(){
        long totalIncome = 0;
        for(Transaction transaction : transactions){
            if(transaction.getType() == TransactionType.INCOME) totalIncome += transaction.getAmount();
        }
        return totalIncome;
    }

    // 전체 지출 합계
    public long getTotalExpense(){
        long totalExpense = 0;
        for(Transaction transaction : transactions){
            if(transaction.getType() == TransactionType.EXPENSE) totalExpense += transaction.getAmount();
        }
        return totalExpense;
    }

    // 현재 잔액 확인
    public long getBalance(){
        return getTotalIncome() - getTotalExpense();
    }

    // 월별 수입
    public long getMonthlyIncome(int year, int month){
        long monthlyIncome = 0;
        YearMonth inputYearMonth = YearMonth.of(year, month);
        for(Transaction transaction : transactions){
            if(transaction.getDate().getYear() == inputYearMonth.getYear() 
                && transaction.getDate().getMonth() == inputYearMonth.getMonth() 
                && transaction.getType() == TransactionType.INCOME) monthlyIncome += transaction.getAmount();
        }
        return monthlyIncome;
    }

    // 월별 지출

    // 월별 잔액
}
