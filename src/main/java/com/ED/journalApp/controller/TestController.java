package com.ED.journalApp.controller;

import com.ED.journalApp.Entity.Laptop;
import com.ED.journalApp.Entity.Student;
import com.ED.journalApp.Repository.LaptopRepo;
import com.ED.journalApp.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/test")
public class TestController {

    @Autowired
    StudentRepo studentRepo;

    @Autowired
    LaptopRepo laptopRepo;

    @GetMapping("/student/{id}")
    public Student fetchbyId(@PathVariable int id)
    {
        Optional<Student> byId = studentRepo.findById(id);
            return byId.orElse(null);
    }

    @PostMapping("/student")
    public Student insertStudent(@RequestBody Student student)
    {
        Student save = studentRepo.save(student);
        return save;
    }

    @GetMapping("/laptop/{id}")
    public Laptop fetchlaptopbyId(@PathVariable int id)
    {
        Optional<Laptop> byId = laptopRepo.findById(id);
        return byId.orElse(null);
    }




    @PostMapping("/laptop")
    public Laptop insertLaptop(@RequestBody Laptop laptop)
    {
        Laptop save = laptopRepo.save(laptop);

        return save;
    }
}
