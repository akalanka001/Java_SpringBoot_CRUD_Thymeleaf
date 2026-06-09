package com.akalanka.demo.controller;

import com.akalanka.demo.model.Student;
import com.akalanka.demo.service.StudentService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

@Controller
@AllArgsConstructor
public class StudentController {

    private final StudentService studentService;

    @GetMapping("/")
    public String getAllStudents(Model model) {
        model.addAttribute("students", studentService.getAllStudents());
        return "index";
    }

    @GetMapping("/add-student")
    public String addNewStudent(Model model) {
        model.addAttribute("student", new Student());
        return "add-student";
    }

    // @Valid triggers validation, BindingResult holds validation errors
    @PostMapping("/add-student")
    public String addNewStudent(
            @Valid @ModelAttribute Student student,
            BindingResult bindingResult) {

        // If there are validation errors, return to the form
        if (bindingResult.hasErrors()) {
            return "add-student";
        }
        studentService.save(student);
        return "redirect:/";
    }

    @GetMapping("/delete/{id}")
    public String deleteStudent(@PathVariable int id) {
        studentService.deleteStudentById(id);
        return "redirect:/";
    }

    @GetMapping("/edit/{id}")
    public String editStudent(@PathVariable int id, Model model) {
        model.addAttribute("student", studentService.getStudentById(id));
        return "edit-student";
    }

    @PostMapping("/edit")
    public String updateStudent(
            @Valid @ModelAttribute Student student,
            BindingResult bindingResult) {

        // If there are validation errors, return to the edit form
        if (bindingResult.hasErrors()) {
            return "edit-student";
        }
        studentService.save(student);
        return "redirect:/";
    }
}