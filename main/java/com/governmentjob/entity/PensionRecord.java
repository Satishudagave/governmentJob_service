package com.governmentjob.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "pension_record")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PensionRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String aadhaar;
    private String pan;
    private String pensionType;
    private Double amount;
    private String status;
}