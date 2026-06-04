package com.governmentjob.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GovernmentRequestDTO {

    private String aadhaar;
    private String pan;

}
