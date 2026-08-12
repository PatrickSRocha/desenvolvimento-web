package com.patrick.desenvolvimento_web.enums;

public enum FieldCustomerEnum {
    
    NAME("name"),
    SINCE("since");

    private final String field;

    private FieldCustomerEnum(String field) {
        this.field = field;
    }

    public String getField() {
        return this.field;
    }

    
}
