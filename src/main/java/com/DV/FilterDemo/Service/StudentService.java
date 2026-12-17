package com.DV.FilterDemo.Service;


import com.DV.FilterDemo.Dto.Student;
import org.springframework.stereotype.Service;

@Service
public class StudentService {

    public void createStudent(Student student){
        System.out.println("student created hai re baba");
        System.out.println(student.getName());
        System.out.println(student.getEmail());
//        System.out.println(student.getId());
    }
}
