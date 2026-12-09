package com.ledger.model;

public enum TransactionType {
    INCOME("수입"),
    EXPENSE("지출");

    private final String name;

    TransactionType(String name){
        this.name = name;
    }

    public String getName(){
        return name;
    }
}