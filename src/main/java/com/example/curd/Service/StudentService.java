package com.example.curd.Service;

import com.example.curd.model.StudentModel;
import com.example.curd.Repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {

    @Autowired
    private StudentRepository studentRepository;

    // Register
    public StudentModel registration(StudentModel studentModel) {

        List<StudentModel> existing = studentRepository.findByNumber(studentModel.getNumber());

        if (!existing.isEmpty()) {
            System.out.println("Number already exists");
            return null;
        }

        return studentRepository.save(studentModel);
    }

    // Get all
    public List<StudentModel> getAll() {
        return studentRepository.findAll();
    }

    // Update
    public StudentModel update(StudentModel studentModel) {

        Optional<StudentModel> fromDb = studentRepository.findById(studentModel.getId());

        if (fromDb.isEmpty()) {
            System.out.println("ID not found for update");
            return null;
        }

        StudentModel existing = fromDb.get();
        existing.setNumber(studentModel.getNumber());

        return studentRepository.save(existing);
    }

    // Delete
    public void delete(StudentModel studentModel) {

        Optional<StudentModel> fromDb = studentRepository.findById(studentModel.getId());

        if (fromDb.isEmpty()) {
            System.out.println("ID not found for delete");
            return;
        }

        studentRepository.deleteById(studentModel.getId());
        System.out.println("Deleted student successfully");
    }
}
