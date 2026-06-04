package com.governmentjob.service;

import com.governmentjob.dto.GovernmentRequestDTO;
import com.governmentjob.dto.GovernmentResponseDTO;
import com.governmentjob.exception.InvalidInputException;
import com.governmentjob.exception.ResourceNotFoundException;
import com.governmentjob.mapper.GovernmentMapper;
import com.governmentjob.repository.GovtRepository;
import com.governmentjob.repository.PensionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GovernmentService {

    private final GovtRepository govtRepo;
    private final PensionRepository pensionRepo;
    private final GovernmentMapper mapper;


    public GovernmentResponseDTO verify(GovernmentRequestDTO req) {

        if ((req.getAadhaar() == null || req.getAadhaar().isEmpty()) &&
                (req.getPan() == null || req.getPan().isEmpty())) {

            throw new InvalidInputException("Either Aadhaar or PAN is required");
        }

        var gov = govtRepo.findByAadhaarOrPan(req.getAadhaar(), req.getPan());
        var pen = pensionRepo.findByAadhaarOrPan(req.getAadhaar(), req.getPan());

        if (gov.isEmpty() && pen.isEmpty()) {
            throw new ResourceNotFoundException("No record found for given input");
        }

        boolean isGov = gov
                .map(e -> "ACTIVE".equalsIgnoreCase(e.getStatus()))
                .orElse(false);

        boolean isPension = pen
                .map(p -> "ACTIVE".equalsIgnoreCase(p.getStatus()))
                .orElse(false);

        return mapper.toResponseDTO(
                req.getAadhaar(),
                req.getPan(),
                isGov,
                isPension
        );
    }


    public String getUserStatus(String aadhaar, String pan) {

        if ((aadhaar == null || aadhaar.isEmpty()) &&
                (pan == null || pan.isEmpty())) {
            throw new InvalidInputException("Either Aadhaar or PAN must be provided");
        }

        var gov = govtRepo.findByAadhaarOrPan(aadhaar, pan);
        var pen = pensionRepo.findByAadhaarOrPan(aadhaar, pan);

        boolean isGov = gov
                .map(e -> "ACTIVE".equalsIgnoreCase(e.getStatus()))
                .orElse(false);

        boolean isPension = pen
                .map(p -> "ACTIVE".equalsIgnoreCase(p.getStatus()))
                .orElse(false);

        if (isGov) {
            return "GOVERNMENT_EMPLOYEE";
        } else if (isPension) {
            return "PENSIONER";
        } else {
            return "NORMAL_PERSON";
        }
    }

}