package com.governmentjob.dto;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class GovernmentResponseDTO {

    private String aadhaar;
    private String pan;
    private boolean isGovernmentEmployee;
    private boolean isPensionHolder;

}
