package com.patrick.desenvolvimento_web.dto.response;

import java.util.List;

import com.patrick.desenvolvimento_web.enums.FieldOrderEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;

public record OrderPageableResponse(

    int page,
    int totalPages,
    int size,
    long totalElements,
    SortEnum sort,
    FieldOrderEnum field,
    boolean first,
    boolean last,
    boolean empty,
    List<OrderResponse> orders
) {}
