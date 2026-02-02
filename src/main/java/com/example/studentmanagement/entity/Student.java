package com.example.studentmanagement.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "students")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer age;

    @Column(nullable = false)
    private Integer subject1;

    @Column(nullable = false)
    private Integer subject2;

    @Column(nullable = false)
    private Integer subject3;

    @Column(nullable = false)
    private Integer subject4;

    @Column(nullable = false)
    private Integer subject5;

    // Transient fields (calculated, not stored)
    @Transient
    private Double percentage;

    @Transient
    private String division;

    // Calculate percentage and division after loading from database
    @PostLoad
    public void calculateResults() {
        this.percentage = (subject1 + subject2 + subject3 + subject4 + subject5) / 5.0;

        if (this.percentage >= 60) {
            this.division = "First Division";
        } else if (this.percentage >= 50) {
            this.division = "Second Division";
        } else {
            this.division = "Fail";
        }
    }
}