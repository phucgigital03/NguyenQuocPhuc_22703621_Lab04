package com.example.student_crud.service;

import com.example.student_crud.model.Student;
import com.example.student_crud.model.Subject;
import com.example.student_crud.repository.StudentRepository;
import com.example.student_crud.repository.SubjectRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepo;

    @Autowired
    private SubjectRepository subjectRepo;

    // READ ALL
    public List<Student> getAllStudents() {
        return studentRepo.findAll();
    }

    // READ ONE
    public Student getStudentById(Integer id) {
        return studentRepo.findById(id).orElse(null);
    }

    // CREATE + UPDATE
    public void saveStudent(Student student, List<Integer> subjectIds) {
        if (subjectIds != null) {
            List<Subject> subjects = subjectRepo.findAllById(subjectIds);
            student.setSubjects(subjects);
        }
        studentRepo.save(student);
    }

    // DELETE
    public void deleteStudent(Integer id) {
        studentRepo.deleteById(id);
    }

    // SEARCH
    public List<Student> searchStudent(String keyword) {
        return studentRepo.findByNameContaining(keyword);
    }

    // SUBJECT
    public List<Subject> getAllSubjects() {
        return subjectRepo.findAll();
    }
}

