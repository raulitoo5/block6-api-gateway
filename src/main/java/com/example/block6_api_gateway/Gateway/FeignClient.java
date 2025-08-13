package com.example.block6_api_gateway.Gateway;

import com.example.block6_api_gateway.Dto.TeacherDto;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

// The url param is the url of the microservice we want to connect to
@org.springframework.cloud.openfeign.FeignClient(url="http://localhost:8081", name="teacherClient")
public interface FeignClient {
    // Here we put the url of the endpoint from the microservice we want to connect to
    @GetMapping("/teachers/teacher/{id}")
    TeacherDto getTeacherById(@PathVariable int id, @RequestParam String outputType);
}
