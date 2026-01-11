package com.example.fee.service;

import com.example.fee.client.StudentClient;
import com.example.fee.dto.FeeRequest;
import com.example.fee.dto.StudentDto;
import com.example.fee.repository.ReceiptRepository;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.math.BigDecimal;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.*;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(MockitoExtension.class)
class FeeServiceTest {

    @Mock
    private StudentClient studentClient;

    @Mock
    private ReceiptRepository repository;

    @InjectMocks
    private FeeService service;

    @Test
    void shouldCollectFee() {
        StudentDto student = new StudentDto();
        student.setStudentId("S1001");
        student.setStudentName("Test");
        student.setGrade("3");
        student.setSchoolName("School");

        when(studentClient.getStudent("S1001")).thenReturn(student);
        when(repository.save(any())).thenAnswer(i -> i.getArgument(0));

        FeeRequest request = new FeeRequest();
        request.setStudentId("S1001");
        request.setFeeType("Tuition");
        request.setAmount(BigDecimal.ONE);
        request.setCurrency("AED");
        request.setCardType("VISA");

        var response = service.collectFee(request);

        assertThat(response.getStudentId()).isEqualTo("S1001");
        verify(repository).save(any());
    }
}
