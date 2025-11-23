package com.example.curd.Repository;

import com.example.curd.model.StudentModel;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface StudentRepository extends JpaRepository<StudentModel, Integer> {
    List<StudentModel> findByNumber(String number);
}
