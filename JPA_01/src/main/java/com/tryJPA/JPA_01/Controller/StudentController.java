package com.tryJPA.JPA_01.Controller;

import com.tryJPA.JPA_01.entity.StudentData;
import com.tryJPA.JPA_01.repo.StudentRepo;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepo studentRepo;

     StudentController(StudentRepo studentRepo){
         this.studentRepo=studentRepo;
     }

     @PostMapping
     public StudentData createStudent(@RequestBody StudentData studentData){
         return studentRepo.save(studentData);
     }

     @GetMapping("/data")
    public List<StudentData> allStudent(){
         return studentRepo.findAll();
     }
     
}
