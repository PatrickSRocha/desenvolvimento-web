package com.patrick.desenvolvimento_web.enums;

public enum FieldProductEnum {
    
        NAME("name"),
        PRICE("price"),
        QUANTITY("quantity");

    private final String field;

    FieldProductEnum(String field) {
        this.field = field;
    }

    public String getField() {
        return this.field;
    }
}
