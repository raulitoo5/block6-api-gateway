package com.example.block6_api_gateway.Service;

import com.example.block6_api_gateway.Dto.TeacherDto;
import com.example.block6_api_gateway.Gateway.FeignClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.server.ResponseStatusException;

@Service
public class GatewayService {

    @Autowired
    private FeignClient feignClient;

    @Autowired
    private RestTemplate restTemplate;

    // Feign
    public TeacherDto getTeacherById(int id, String outputType){
        try{
            return feignClient.getTeacherById(id, outputType);
        } catch (Exception e){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher not found");
        }
    }

    // RestTemplate

    public TeacherDto getTeacherRestTemplate(int id, String outputType) {
        try {
            return restTemplate.getForObject(
                    "http://localhost:8081/teachers/teacher/{id}?outputType={outputType}",
                    TeacherDto.class,
                    id, outputType
            );
        } catch (HttpClientErrorException.NotFound e) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Teacher not found");
        }
    }
}
