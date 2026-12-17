package com.DV.FilterDemo.Controller;


import com.DV.FilterDemo.Dto.Student;
import com.DV.FilterDemo.Service.StudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("api/student")
public class StudentController {


    @Autowired
    private StudentService studentService;

    @PostMapping
    public ResponseEntity<String> create(@RequestBody Student student){
        return ResponseEntity.ok("done");
    }
}
