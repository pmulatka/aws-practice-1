package com.javaexpress.aws_restapi.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class APIResponse {
    private String message;
    @Builder.Default
    private LocalDateTime timestamp= LocalDateTime.now();
}
