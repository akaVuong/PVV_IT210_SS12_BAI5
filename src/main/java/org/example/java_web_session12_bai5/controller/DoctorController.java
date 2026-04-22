package org.example.java_web_session12_bai5.controller;

import org.example.java_web_session12_bai5.model.Doctor;
import org.example.java_web_session12_bai5.service.DoctorService;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/doctors")
public class DoctorController {

    private final DoctorService service;

    @Value("${hospital.name}")
    private String hospitalName;

    public DoctorController(DoctorService service) {
        this.service = service;
    }

    @GetMapping
    public String list(Model model) {
        model.addAttribute("doctors", service.findAll());
        model.addAttribute("hospitalName", hospitalName);
        return "list";
    }

    @GetMapping("/add")
    public String showForm(Model model) {
        model.addAttribute("doctor", new Doctor());
        return "form";
    }

    @PostMapping("/add")
    public String add(@ModelAttribute Doctor doctor) {
        service.save(doctor);
        return "redirect:/doctors";
    }

    @GetMapping("/search")
    public String search(@RequestParam String phone, Model model) {
        model.addAttribute("doctor", service.findByPhone(phone));
        return "result";
    }
}