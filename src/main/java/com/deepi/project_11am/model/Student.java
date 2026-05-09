package com.deepi.project_11am.model;

import jakarta.persistence.*;
import lombok.Data;
@Entity(name="sms_student")
@Data
public class Student {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;
    String name;
    @Column(unique = true)
    String email;
    String department;
    String grade;



}
