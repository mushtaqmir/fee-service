package com.example.fee.client;

import com.example.fee.dto.StudentDto;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(
        name = "student-service",
        url = "http://localhost:8081"
    //,configuration = FeignConfig.class
)
public interface StudentClient {

    @GetMapping("/students/{studentId}")
    StudentDto getStudent(@PathVariable("studentId")  String studentId);
}
