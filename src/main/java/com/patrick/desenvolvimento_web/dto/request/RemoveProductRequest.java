package com.patrick.desenvolvimento_web.dto.request;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record RemoveProductRequest(

    @NotNull(message="A quantidade removida não pode ser nula.")
    @Min(value=0, message="A quantidade removida deve ser maior que 0.")
    Integer removeQuantity
) {}
