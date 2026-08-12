package com.patrick.desenvolvimento_web.dto.response;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.patrick.desenvolvimento_web.enums.StatusEnum;

public record OrderResponse(

    UUID id,
    CustomerResponse customerId,
    ProductResponse productId,
    LocalDateTime createdAt,
    Integer quantity,
    StatusEnum status,
    BigDecimal totalValue
) {}
