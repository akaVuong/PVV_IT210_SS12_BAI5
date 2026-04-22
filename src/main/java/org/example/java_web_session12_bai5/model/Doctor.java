package org.example.java_web_session12_bai5.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class Doctor {
    private String id;
    private String name;
    private String specialty;
    private int experience;
    private String phone;
    private String address;
    private LocalDate startDate;
    private String avatar;
}