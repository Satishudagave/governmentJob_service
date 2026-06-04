package com.governmentjob.controller;

import com.governmentjob.dto.GovernmentRequestDTO;
import com.governmentjob.dto.GovernmentResponseDTO;
import com.governmentjob.response.ApiResponse;
import com.governmentjob.service.GovernmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/verify")
@RequiredArgsConstructor
public class GovernmentController {

    private final GovernmentService service;

    // ✅ Single API
    @PostMapping
    public ResponseEntity<ApiResponse<GovernmentResponseDTO>> verify(
            @RequestBody GovernmentRequestDTO req) {

        GovernmentResponseDTO result = service.verify(req);

        return ResponseEntity.ok(
                new ApiResponse<>("SUCCESS", "Verification completed", result ,false)
        );
    }

    // ✅ Bulk API
    @PostMapping("/bulk")
    public ResponseEntity<ApiResponse<List<GovernmentResponseDTO>>> verifyBulk(
            @RequestBody List<GovernmentRequestDTO> requests) {

        List<GovernmentResponseDTO> results =
                requests.stream().map(service::verify).toList();

        return ResponseEntity.ok(
                new ApiResponse<>("SUCCESS", "Bulk verification completed", results,false)
        );
    }


    @GetMapping("/status")
    public ResponseEntity<ApiResponse<String>> getStatus(
            @RequestParam(required = false) String aadhaar,
            @RequestParam(required = false) String pan) {

        String result = service.getUserStatus(aadhaar, pan);
        boolean isSuccess = result != null && !result.isEmpty();

        return ResponseEntity.ok(
                new ApiResponse<>("SUCCESS", "Status fetched successfully", result ,isSuccess)
        );
    }

}