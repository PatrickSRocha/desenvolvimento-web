package com.patrick.desenvolvimento_web.dto.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateCustomerRequest(

    @NotBlank(message="O novo nome deve ser informado.")
    String updateName
) {}
