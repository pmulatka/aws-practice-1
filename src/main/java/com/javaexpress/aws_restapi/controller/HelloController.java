package com.javaexpress.aws_restapi.controller;

import com.javaexpress.aws_restapi.dto.APIResponse;
import com.javaexpress.aws_restapi.service.HelloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/health")
public class HelloController {
    HelloService helloService;

    public HelloController(HelloService helloService) {
        this.helloService = helloService;
    }

    @GetMapping("/hello")
    public ResponseEntity<APIResponse> getResponse() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(helloService.getHealthAStatus());
    }
}
