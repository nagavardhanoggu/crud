package com.example.curd.Controller;

import com.example.curd.model.StudentModel;
import com.example.curd.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
public class StudentController {

    @Autowired
    private StudentService studentService;

    // Load main page
    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("students", studentService.getAll());
        return "index";  // loads index.html
    }

    // Register
    @PostMapping("/register")
    public String register(StudentModel studentModel, Model model) {
        studentService.registration(studentModel);
        model.addAttribute("students", studentService.getAll());
        return "index";
    }

    // Update
    @PostMapping("/update")
    public String update(StudentModel studentModel, Model model) {
        studentService.update(studentModel);
        model.addAttribute("students", studentService.getAll());
        return "index";
    }

    // Delete
    @PostMapping("/delete")
    public String delete(StudentModel studentModel, Model model) {
        studentService.delete(studentModel);
        model.addAttribute("students", studentService.getAll());
        return "index";
    }
}
