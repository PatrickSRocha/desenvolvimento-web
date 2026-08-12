package com.patrick.desenvolvimento_web.enums;

public enum SortEnum {
    
    DESC("desc"),
    ASC("asc");

    private final String sort;

    SortEnum(String sort) {
        this.sort = sort;
    }

    public String getSort(){
        return this.sort;
    }

    
}
