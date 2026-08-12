package com.patrick.desenvolvimento_web.dto.request;

import jakarta.validation.constraints.NotBlank;

public record UpdateNameProductRequest(

    @NotBlank(message="O nome novo deve ser informado.")
    String updateName
) {}
