package com.javaexpress.aws_restapi.service;

import com.javaexpress.aws_restapi.dto.APIResponse;
import org.springframework.stereotype.Service;

@Service
public class HelloService {

    public APIResponse getHealthAStatus(){
        return APIResponse.builder()
                            .message("I am running fine")
                            .build();

    }
}
