package com.crud.demo.config;


import com.crud.demo.model.Student;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.*;

@Configuration
public class ApplicationConfig {

    @Bean
    public List<Student> getStudentDB(){
        System.out.println("Initi Student from DB");
        List<Student>students=new ArrayList<>();
        Student s1=new Student("Vipul1",22,"a@gmail.com",1);
        Student s2=new Student("Vipul2",23,"b@gmail.com",2);
        Student s3=new Student("Vipul3",24,"d@gmail.com",3);
        Student s4=new Student("Vipul4",25,"e@gmail.com",4);
        students.add(s1);
        students.add(s2);
        students.add(s3);
        students.add(s4);
        return students;


    }

}
