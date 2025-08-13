package com.example.block6_api_gateway.Controller;

import com.example.block6_api_gateway.Dto.TeacherDto;
import com.example.block6_api_gateway.Service.GatewayService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

// This controller is the endpoint we are going to call from postman
// Then this controller will call the gateway and the gateway will call
// to the endpoint of the other microservice
@RestController
@RequestMapping("/gateway")
public class GatewayController {

    @Autowired
    private GatewayService gatewayService;

    @GetMapping("/teacher-feign/{id}")
    TeacherDto getTeacherById(@PathVariable int id, @RequestParam String outputType){
        return gatewayService.getTeacherById(id, outputType);
    }

    @GetMapping("/teacher-restTemplate/{id}")
    TeacherDto getTeacherByIdRestTemplate(@PathVariable int id, @RequestParam String outputType){
        return gatewayService.getTeacherRestTemplate(id, outputType);
    }
}
