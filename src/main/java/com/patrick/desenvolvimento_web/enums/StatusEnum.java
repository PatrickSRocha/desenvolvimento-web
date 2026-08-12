package com.patrick.desenvolvimento_web.enums;

public enum StatusEnum {
    
    PENDING("pending"),
    PROCESS("process");

    private final String status;

    StatusEnum(String status){
        this.status = status;
    }

    public String getStatus() {
        return this.status; 
    }
}
