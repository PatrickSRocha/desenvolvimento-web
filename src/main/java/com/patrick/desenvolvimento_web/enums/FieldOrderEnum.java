package com.patrick.desenvolvimento_web.enums;

public enum FieldOrderEnum {
    
    NAME_CUSTOMER("customer.name"),
    SINCE_CUSTOMER("customer.since"),
    NAME_PRODUCT("product.name"),
    PRICE_PRODUCT("product.price"),
    QUANTITY_PRODUCT("product.quantity"),
    QUANTITY("quantity"),
    CREATED_AT("createdAt"),
    STATUS("status");

    private final String field;

    FieldOrderEnum(String field) {
        this.field = field;
    }

    public String getField() {
        return this.field;
    }
}
