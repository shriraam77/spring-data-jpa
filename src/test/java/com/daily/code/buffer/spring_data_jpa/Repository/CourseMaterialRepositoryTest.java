package com.daily.code.buffer.spring_data_jpa.Repository;

import com.daily.code.buffer.spring_data_jpa.Entity.Course;
import com.daily.code.buffer.spring_data_jpa.Entity.CourseMaterial;
import com.daily.code.buffer.spring_data_jpa.Entity.Student;
import com.daily.code.buffer.spring_data_jpa.Entity.Teacher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class CourseMaterialRepositoryTest {

    @Autowired
    private CourseMaterialRepository courseMaterialRepository;

    @Test
    public void saveCourseMaterial() {
        Course course = Course.builder()
                .title("Spring Boot")
                .credit(6)
                .build();

        CourseMaterial courseMaterial = CourseMaterial.builder()
                .course(course)
                .url("www.udemy.com")
                .build();
        courseMaterialRepository.save(courseMaterial);
    }

    @Test
    public void printAllCourseMaterials() {
        List<CourseMaterial> courseMaterials = courseMaterialRepository.findAll();
        System.out.println("Course Materials: " + courseMaterials);
    }



}