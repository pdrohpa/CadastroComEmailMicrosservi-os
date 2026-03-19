package com.ms.email;
import java.util.UUID;

public record EmailRecordDto(
        UUID userId,
        String emailTo,
        String subject,
        String text
) { }
