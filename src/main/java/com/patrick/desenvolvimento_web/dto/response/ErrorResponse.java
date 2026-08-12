package com.patrick.desenvolvimento_web.dto.response;

import java.time.LocalDateTime;

public record ErrorResponse(

    LocalDateTime date,
    int status,
    String erro,
    String message,
    String path
) {}
