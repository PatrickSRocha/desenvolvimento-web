package com.patrick.desenvolvimento_web.dto.response;

import java.util.List;

import com.patrick.desenvolvimento_web.enums.FieldCustomerEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;

public record CustomerPageableResponse(

    int page,
    int totalPages,
    int size,
    long totalElements,
    SortEnum sort,
    FieldCustomerEnum field,
    boolean first,
    boolean last,
    boolean empty,
    List<CustomerResponse> customers
) {}
