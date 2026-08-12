package com.patrick.desenvolvimento_web.dto.response;

import java.time.LocalDateTime;
import java.util.UUID;

public record CustomerResponse(
    
    UUID id,
    String name,
    LocalDateTime since
) {}
