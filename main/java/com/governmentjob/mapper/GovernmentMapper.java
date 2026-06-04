package com.governmentjob.mapper;

import com.governmentjob.dto.GovernmentResponseDTO;
import org.springframework.stereotype.Component;

@Component
public class GovernmentMapper {

    public GovernmentResponseDTO toResponseDTO(
            String aadhaar,
            String pan,
            boolean isGov,
            boolean isPension) {

        return new GovernmentResponseDTO(
                aadhaar,
                pan,
                isGov,
                isPension
        );
    }
}