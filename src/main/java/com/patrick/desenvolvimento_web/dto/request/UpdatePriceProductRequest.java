package com.patrick.desenvolvimento_web.dto.request;

import java.math.BigDecimal;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Digits;

public record UpdatePriceProductRequest(

    @DecimalMin(value="0.00", message="O preço novo deve ser maior que 0.")
    @Digits(integer=10, fraction=2, message="O preço deve ter no máximo 2 casas decimais.")
    BigDecimal updatePrice
) {}
