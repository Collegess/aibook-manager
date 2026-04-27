package com.example.bookmanagerbackendai.enums;

public enum BorrowStatus {
    BORROWED("借出中"),
    RETURNED("已归还"),
    OVERDUE("已逾期");

    private final String description;

    BorrowStatus(String description) {
        this.description = description;
    }

    public String getDescription() {
        return description;
    }
}