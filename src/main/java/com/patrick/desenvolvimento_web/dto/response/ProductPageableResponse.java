package com.patrick.desenvolvimento_web.dto.response;

import java.util.List;

import com.patrick.desenvolvimento_web.enums.FieldProductEnum;
import com.patrick.desenvolvimento_web.enums.SortEnum;

public record ProductPageableResponse(

    int page,
    int totalPages,
    int size,
    long totalElements,
    SortEnum sort,
    FieldProductEnum field,
    boolean first,
    boolean last,
    boolean empty,
    List<ProductResponse> products
) {}
