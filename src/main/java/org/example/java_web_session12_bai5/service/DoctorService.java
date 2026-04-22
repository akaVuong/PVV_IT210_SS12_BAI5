package org.example.java_web_session12_bai5.service;

import org.example.java_web_session12_bai5.model.Doctor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DoctorService {

    private final List<Doctor> doctors = new ArrayList<>();

    public List<Doctor> findAll() {
        return doctors;
    }

    public void save(Doctor doctor) {
        doctors.add(doctor);
    }

    public Doctor findByPhone(String phone) {
        return doctors.stream()
                .filter(d -> d.getPhone().equals(phone))
                .findFirst()
                .orElse(null);
    }
}
