package com.patrick.desenvolvimento_web.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductRequest(

    @NotBlank(message="O nome deve ser informado.")
    String name,

    @DecimalMin(value="0.00", message="O preço deve ser maior que 0.")
    @Digits(integer=10, fraction=2, message="O preço deve ter no máximo 2 casas decimais.")
    BigDecimal price,

    @NotNull(message="A quantidade não pode ser nula.")
    @Min(value=0, message="A quantidade deve ser maior que 0.")
    Integer quantity
) {}
