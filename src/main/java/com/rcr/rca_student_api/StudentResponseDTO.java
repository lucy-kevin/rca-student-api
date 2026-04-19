package com.rcr.rca_student_api;

import lombok.Data;

@Data
public class StudentResponseDTO {
    private Long id;
    private String name;
    private String email;
    private String country;
    private String trackOfInterest;
    private String status;
}
