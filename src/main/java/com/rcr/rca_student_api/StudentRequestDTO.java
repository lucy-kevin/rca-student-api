package com.rcr.rca_student_api;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class StudentRequestDTO {


    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email must be valid")
    private String email;

    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "Track of interest is required")
    private String trackOfInterest;

    @NotBlank(message = "Gender is required")
    private String gender;

    @Min(value = 18, message = "Must be at least 18 years old")
    private int age;

    @Min(value = 6, message = "Must have at least 1 hour available")
    private int hoursAvailable;
}
