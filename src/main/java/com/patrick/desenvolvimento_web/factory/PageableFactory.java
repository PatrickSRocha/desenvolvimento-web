package com.patrick.desenvolvimento_web.factory;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Component;

import com.patrick.desenvolvimento_web.enums.FieldCustomerEnum;
import com.patrick.desenvolvimento_web.enums.FieldOrderEnum;
import com.patrick.desenvolvimento_web.enums.FieldProductEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;

@Component
public class PageableFactory {
    
    public Sort.Direction enumToSort(SortEnum sort){
        return Sort.Direction.fromString(sort.name());
    }
    
    public Pageable pageable(int page, int size, SortEnum sort, String field) {
        return PageRequest.of(
            page, 
            size,
            Sort.by(enumToSort(sort), field));
    }

    public Pageable createCustomerPageable(int page, int size, SortEnum sort, FieldCustomerEnum field) {
        return pageable(page, size, sort, field.getField());
    }
    
    public Pageable createOrderPageable(int page, int size, SortEnum sort, FieldOrderEnum field) {
        return pageable(page, size, sort, field.getField());
    }

    public Pageable createProductPageable(int page, int size, SortEnum sort, FieldProductEnum field) {
        return pageable(page, size, sort, field.getField());
    }
}
