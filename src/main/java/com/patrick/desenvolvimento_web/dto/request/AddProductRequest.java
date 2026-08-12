package com.patrick.desenvolvimento_web.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record AddProductRequest(

    @NotNull(message="A quantidade adicionada não pode ser nula.")
    @Min(value=0, message="A quantidade adicionada deve ser maior que 0.")
    Integer addQuantity
) {}
