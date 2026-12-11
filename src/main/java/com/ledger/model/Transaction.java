package com.ledger.model;

import java.time.LocalDate;

public class Transaction {
    private final int id;
    private static int nextId = 1;
    private TransactionType type;
    private Category category;
    private String description;
    private long amount;
    private LocalDate date;

    public Transaction(TransactionType type, Category category, String description, long amount, LocalDate date){
        validateAmount(amount);
        this.id = nextId++;
        this.type = type;
        this.category = category;
        this.description = description;
        this.amount = amount;
        this.date = date;
    }

    private void validateAmount(long amount){
        if(amount < 0) throw new IllegalArgumentException("금액은 0보다 커야합니다.");
    }

    public int getId(){
        return id;
    }

    public TransactionType getType(){
        return type;
    }

    public Category getCategory(){
        return category;
    }

    public String getDescription(){
        return description;
    }

    public long getAmount(){
        return amount;
    }

    public LocalDate getDate(){
        return date;
    }

    public void setType(TransactionType type){
        this.type = type;
    }

    public void setCategory(Category category){
        this.category = category;
    }

    public void setAmount(long amount){
        validateAmount(amount);
        this.amount = amount;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public void setDate(LocalDate date){
        this.date = date;
    }

    @Override
    public String toString(){
        return id + "번 내용: " + type.getName() + ", " + category.getName() + ", " + description + ", " + amount + "원, " + date;
    }
}