package com.example.student_crud.service;


import com.example.student_crud.model.Subject;
import com.example.student_crud.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SubjectService {

    @Autowired
    private SubjectRepository subjectRepo;

    // READ ALL
    public List<Subject> getAllSubjects() {
        return subjectRepo.findAll();
    }

    // READ ONE
    public Subject getSubjectById(Integer id) {
        return subjectRepo.findById(id).orElse(null);
    }

    // CREATE + UPDATE
    public void saveSubject(Subject subject) {
        subjectRepo.save(subject);
    }

    // DELETE
    public void deleteSubject(Integer id) {
        subjectRepo.deleteById(id);
    }

    // SEARCH
    public List<Subject> searchSubject(String keyword) {
        return subjectRepo.findByNameContaining(keyword);
    }
}

