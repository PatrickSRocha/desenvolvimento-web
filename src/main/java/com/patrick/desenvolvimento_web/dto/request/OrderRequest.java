package com.patrick.desenvolvimento_web.dto.request;

import java.util.UUID;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record OrderRequest(

    @NotNull(message="O Id do cliente deve ser informado.")
    UUID customerId,
    
    @NotNull(message="O Id do produto deve ser informado.")
    UUID productId,

    @NotNull(message="A quantidade não pode ser nula.")
    @Min(value=1, message="A quantidade deve ser maior que 0.")
    Integer quantity
) {}
