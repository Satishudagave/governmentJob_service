package com.governmentjob.repository;

import com.governmentjob.entity.PensionRecord;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface PensionRepository extends JpaRepository<PensionRecord, Long> {

    Optional<PensionRecord> findByAadhaarOrPan(String aadhaar, String pan);
}