package com.example.fee.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ReceiptResponse {

    private String receiptNumber;
    private String studentId;
    private String studentName;
    private String schoolName;
    private String grade;
    private String feeType;
    private BigDecimal amount;
    private String currency;
    private String cardType;
    private LocalDateTime transactionDateTime;
    private String status;

    // getters & setters
}
