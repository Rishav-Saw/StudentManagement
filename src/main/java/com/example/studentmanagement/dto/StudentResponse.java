package com.example.studentmanagement.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponse {
    private Long id;
    private String name;
    private Integer age;
    private Integer subject1;
    private Integer subject2;
    private Integer subject3;
    private Integer subject4;
    private Integer subject5;
    private Double percentage;
    private String division;
}