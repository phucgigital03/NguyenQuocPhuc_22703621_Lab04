package com.example.student_crud.controller;

import com.example.student_crud.model.Student;
import com.example.student_crud.model.Subject;
import com.example.student_crud.service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService service;

    // READ
    @GetMapping
    public String list(Model model) {
        model.addAttribute("students", service.getAllStudents());
        return "students";
    }

    // SEARCH
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        model.addAttribute("students", service.searchStudent(keyword));
        return "students";
    }

    // CREATE FORM
    @GetMapping("/new")
    public String addForm(Model model) {
        model.addAttribute("student", new Student());
        model.addAttribute("subjects", service.getAllSubjects());
        return "student-form";
    }

    // UPDATE FORM
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("student", service.getStudentById(id));
        model.addAttribute("subjects", service.getAllSubjects());
        return "student-form";
    }

    // SAVE (CREATE + UPDATE)
    @PostMapping("/save")
    public String save(
            @ModelAttribute Student student,
            @RequestParam(required = false) List<Integer> subjectIds
    ) {
        service.saveStudent(student, subjectIds);
        return "redirect:/students";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.deleteStudent(id);
        return "redirect:/students";
    }
}

