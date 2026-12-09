package com.ledger.model;

public enum Category {
    SALARY("급여"),
    FOOD("식비"),
    TRANSPORT("교통비"),
    SHOPPING("쇼핑"),
    CULTURE("문화생활"),
    MEDICAL("의료비"),
    FIXED("고정비"),
    HOBBY("취미"),
    STUDY("공부"),
    CELEBRATION("경조사"),
    ETC("기타");

    private final String name;

    Category(String name){
        this.name = name;
    }
    
    public String getName() {
        return name;
    }
}