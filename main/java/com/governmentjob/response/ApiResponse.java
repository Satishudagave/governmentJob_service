package com.governmentjob.response;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ApiResponse<T> {

    private String status;
    private String message;
    private T data;
    private boolean success;
    private LocalDateTime timestamp;

    public ApiResponse(String status, String message,  T data ,boolean success) {
        this.status = status;
        this.message = message;
        this.data = data;
        this.success = success;
        this.timestamp = LocalDateTime.now();
    }

    // getters
}