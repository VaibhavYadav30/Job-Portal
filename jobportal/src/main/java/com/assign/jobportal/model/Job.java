package com.assign.jobportal.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;

@Entity
@Table(name = "jobs")
@Data
public class Job {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String company;
    private String location;
    private String type;
    private String salary;
    private String skills;

    @Column(length = 2000)
    private String description;

    private String experience;
    private String email;
    private LocalDate postedDate;

    @PrePersist
    public void setDate() {
        this.postedDate = LocalDate.now();
    }
}