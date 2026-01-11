package com.example.fee.controller;

import com.example.fee.service.FeeService;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(FeeController.class)
class FeeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private FeeService service;

    @Test
    void shouldCollectFee() throws Exception {
        Mockito.when(service.collectFee(Mockito.any()))
                .thenReturn(new com.example.fee.dto.ReceiptResponse());

        mockMvc.perform(post("/fees/collect")
                .contentType(MediaType.APPLICATION_JSON)
                .content("""
                {
                  "studentId":"S1001",
                  "feeType":"Tuition",
                  "amount":10,
                  "currency":"AED",
                  "cardType":"VISA"
                }
                """))
                .andExpect(status().isCreated());
    }
}
