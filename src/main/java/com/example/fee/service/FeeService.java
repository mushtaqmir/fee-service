package com.example.fee.service;

import com.example.fee.client.StudentClient;
import com.example.fee.dto.FeeRequest;
import com.example.fee.dto.ReceiptResponse;
import com.example.fee.dto.StudentDto;
import com.example.fee.entity.Receipt;
import com.example.fee.exception.StudentNotFoundException;
import com.example.fee.exception.StudentServiceException;
import com.example.fee.repository.ReceiptRepository;
import feign.FeignException;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import io.github.resilience4j.timelimiter.annotation.TimeLimiter;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@Slf4j
public class FeeService {

    private final StudentClient studentClient;
    private final ReceiptRepository repository;

    public FeeService(StudentClient studentClient, ReceiptRepository repository) {
        this.studentClient = studentClient;
        this.repository = repository;
    }

  @Retry(name = "externalServiceCb")
  @CircuitBreaker(name = "externalServiceCb", fallbackMethod = "studentFallback")
    public ReceiptResponse collectFee(FeeRequest request) {

        StudentDto student = studentClient.getStudent(request.getStudentId());

        //StudentDto student = getStudentOrThrow(request.getStudentId());

        Receipt receipt = new Receipt();
        receipt.setStudentId(student.getStudentId());
        receipt.setStudentName(student.getStudentName());
        receipt.setSchoolName(student.getSchoolName());
        receipt.setGrade(student.getGrade());
        receipt.setFeeType(request.getFeeType());
        receipt.setAmount(request.getAmount());
        receipt.setCurrency(request.getCurrency());
        receipt.setCardType(request.getCardType());

        return map(repository.save(receipt));
    }



  /// Fixed fallback:
  private ReceiptResponse studentFallback(FeeRequest request, Throwable ex) {
    log.error("Student service is down. Cannot fetch studentId: {}", request, ex);
    // Return default object or throw custom exception
    throw new StudentServiceException(
        "Student service unavailable. Please try again later."
    );
  }

//    @Retry(name = "externalServiceCb")
//    @CircuitBreaker(name = "externalServiceCb", fallbackMethod = "studentFallback")
    public StudentDto getStudentOrThrow(String studentId) {
      return studentClient.getStudent(studentId);

//        try {
//            return studentClient.getStudent(studentId);
//        } catch (FeignException.NotFound ex) {
//            log.info("Execption in method :: {}",ex.contentUTF8());
//            throw new StudentNotFoundException(
//                ex.contentUTF8()
//            );
//        }
    }



    public ReceiptResponse getByReceiptNumber(String receiptNumber) {
        Receipt receipt = repository.findByReceiptNumber(receiptNumber)
                .orElseThrow(() -> new StudentServiceException("Receipt not found"));
        return map(receipt);
    }

    public List<ReceiptResponse> getByStudentId(String studentId) {
        return repository.findByStudentId(studentId).stream()
                .map(this::map)
                .toList();
    }

    private ReceiptResponse map(Receipt receipt) {
        ReceiptResponse response = new ReceiptResponse();
        response.setReceiptNumber(receipt.getReceiptNumber());
        response.setStudentId(receipt.getStudentId());
        response.setStudentName(receipt.getStudentName());
        response.setSchoolName(receipt.getSchoolName());
        response.setGrade(receipt.getGrade());
        response.setFeeType(receipt.getFeeType());
        response.setAmount(receipt.getAmount());
        response.setCurrency(receipt.getCurrency());
        response.setCardType(receipt.getCardType());
        response.setTransactionDateTime(receipt.getTransactionDateTime());
        response.setStatus(receipt.getStatus());
        return response;
    }
}
