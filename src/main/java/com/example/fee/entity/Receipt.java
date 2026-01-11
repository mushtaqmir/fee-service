package com.example.fee.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "receipts")
@Getter
@Setter
public class Receipt {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String receiptNumber = UUID.randomUUID().toString();
    private String studentId;
    private String studentName;
    private String schoolName;
    private String grade;

    private String feeType;
    private BigDecimal amount;
    private String currency;
    private String cardType;

    private LocalDateTime transactionDateTime = LocalDateTime.now();
    private String status = "SUCCESS";

    // getters & setters
}
