package com.example.student_crud.controller;


import com.example.student_crud.model.Student;
import com.example.student_crud.model.Subject;
import com.example.student_crud.repository.StudentRepository;
import com.example.student_crud.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentRegisterController {

    @Autowired
    private StudentRepository studentRepository;

    @Autowired
    private SubjectRepository subjectRepository;

    @GetMapping("/register/{id}")
    public String registerForm(
            @PathVariable Integer id,
            Model model) {

        Student student = studentRepository.findById(id).orElseThrow();
        List<Subject> subjects = subjectRepository.findAll();

        model.addAttribute("student", student);
        model.addAttribute("subjects", subjects);

        return "student-register";
    }

    @PostMapping("/register")
    public String register(
            @RequestParam Integer studentId,
            @RequestParam List<Integer> subjectIds) {

        Student student = studentRepository.findById(studentId).orElseThrow();
        List<Subject> subjects = subjectRepository.findAllById(subjectIds);

        student.setSubjects(subjects);
        studentRepository.save(student);

        return "redirect:/students";
    }
}
