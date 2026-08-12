package com.patrick.desenvolvimento_web.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CustomerRequest(
    
    @NotBlank(message="O nome deve ser informado.")
    String name
) {}
