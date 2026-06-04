package com.governmentjob.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "government_employee")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GovernmentEmployee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String aadhaar;
    private String pan;
    private String name;
    private String department;
    private String status;
}