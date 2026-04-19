package com.rcr.rca_student_api;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "students")
public class Student {

    @Id
    @GeneratedValue(strategy  = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Please add a right email")
    private String email;

    @NotBlank(message = "Country is required")
    private String country;

    @NotBlank(message = "Track is required")
    private String trackOfInterest;

    @NotBlank(message = "Gender is required")
    private String gender;


    @Min(value = 18, message = "Must be at least 18 years old")
    private int age;

    @Min(value = 5, message = "Must be atleast 5 hours")
    private int hoursAvailable;

    private String status = "ENROLLED";



}
