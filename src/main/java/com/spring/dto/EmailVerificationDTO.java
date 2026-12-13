
package com.spring.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class EmailVerificationDTO {

    private String verificationId;
    private String otp;
    private String purpose;
    private LocalDateTime expiresAt;
    private boolean isUsed;
    private String userId;
    private String pendingId;
}