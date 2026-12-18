package com.daily.code.buffer.spring_data_jpa.Repository;

import com.daily.code.buffer.spring_data_jpa.Entity.Course;
import com.daily.code.buffer.spring_data_jpa.Entity.Teacher;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class TeacherRepositoryTest {

    @Autowired
    private TeacherRepository teacherRepository;

    @Test
    public void saveTeacher() {

        Course javaCourse = Course.builder()
                .title("Java")
                .credit(6)
                .build();

        Course pythonCourse = Course.builder()
                .title("Python")
                .credit(5)
                .build();

        Teacher teacher = Teacher.builder()
                .firstName("Navin")
                .lastName("Reddy")
             //   .courses(List.of(javaCourse, pythonCourse))
                .build();

        teacherRepository.save(teacher);
    }

}