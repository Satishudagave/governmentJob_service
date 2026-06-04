package com.governmentjob.repository;

import com.governmentjob.entity.GovernmentEmployee;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface GovtRepository extends JpaRepository<GovernmentEmployee, Long> {

    Optional<GovernmentEmployee> findByAadhaarOrPan(String aadhaar, String pan);
}