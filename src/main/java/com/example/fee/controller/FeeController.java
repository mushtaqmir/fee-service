package com.example.fee.controller;

import com.example.fee.dto.FeeRequest;
import com.example.fee.dto.ReceiptResponse;
import com.example.fee.service.FeeService;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class FeeController {

    private final FeeService service;

    public FeeController(FeeService service) {
        this.service = service;
    }

    @Operation(summary = "Collect fee and generate receipt")
    @PostMapping("/fees/collect")
    @ResponseStatus(HttpStatus.CREATED)
    public ReceiptResponse collectFee(@Valid @RequestBody FeeRequest request) {
        return service.collectFee(request);
    }

    @Operation(summary = "Get receipt by receipt number")
    @GetMapping("/receipts/{receiptNumber}")
    public ReceiptResponse getReceipt(@PathVariable("receiptNumber") String receiptNumber) {
        return service.getByReceiptNumber(receiptNumber);
    }

    @Operation(summary = "Get receipts by studentId")
    @GetMapping("/receipts/student/{studentId}")
    public List<ReceiptResponse> getByStudent(@PathVariable("studentId") String studentId) {
        return service.getByStudentId(studentId);
    }
}
