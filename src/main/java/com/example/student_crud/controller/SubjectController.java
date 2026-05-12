package com.example.student_crud.controller;

import com.example.student_crud.model.Subject;
import com.example.student_crud.service.SubjectService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/subjects")
public class SubjectController {

    @Autowired
    private SubjectService service;

    // READ
    @GetMapping
    public String list(Model model) {
        model.addAttribute("subjects", service.getAllSubjects());
        return "subjects";
    }

    // SEARCH
    @GetMapping("/search")
    public String search(@RequestParam String keyword, Model model) {
        model.addAttribute("subjects", service.searchSubject(keyword));
        return "subjects";
    }

    // CREATE FORM
    @GetMapping("/new")
    public String addForm(Model model) {
        model.addAttribute("subject", new Subject());
        return "subject-form";
    }

    // UPDATE FORM
    @GetMapping("/edit/{id}")
    public String editForm(@PathVariable Integer id, Model model) {
        model.addAttribute("subject", service.getSubjectById(id));
        return "subject-form";
    }

    // SAVE (CREATE + UPDATE)
    @PostMapping("/save")
    public String save(@ModelAttribute Subject subject) {
        service.saveSubject(subject);
        return "redirect:/subjects";
    }

    // DELETE
    @GetMapping("/delete/{id}")
    public String delete(@PathVariable Integer id) {
        service.deleteSubject(id);
        return "redirect:/subjects";
    }
}
