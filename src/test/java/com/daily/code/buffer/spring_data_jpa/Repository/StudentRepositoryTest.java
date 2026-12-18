package com.daily.code.buffer.spring_data_jpa.Repository;

import com.daily.code.buffer.spring_data_jpa.Entity.Guardian;
import com.daily.code.buffer.spring_data_jpa.Entity.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
//@DataJpaTest
class StudentRepositoryTest {

    @Autowired
    private StudentRepository studentRepository;

    @Test
    public void saveStudent() {
        Student student = Student.builder()
                .firstName("Shiva")
                .lastName("Kumar")
                .emailId("shiva@example.com")
//                .guardianEmail("guardian@example.com")
//                .guardianMobile("1234567890")
//                .guardianName("Guardian Name")
                .build();

        studentRepository.save(student);
    }

    @Test
    public void saveStudentWithGuardian() {
        Guardian guardian = Guardian.builder()
                .name("Guardian Name 234")
                .email("guardian234@example.com")
                .mobile("1234567890")
                .build();

        Student student = Student.builder()
                .firstName("Shriraam")
                .lastName("K")
                .emailId("shriraam234@example.com")
                .guardian(guardian)
                .build();

        studentRepository.save(student);
    }

    @Test
    public void findAllStudents() {
        List<Student> students = (List<Student>) studentRepository.findAll();
        System.out.println("Students: " + students);
    }

    @Test
    public void findByFirstName() {
        List <Student> students =
        studentRepository.findByFirstName("Shriraam");
        System.out.println(students);
    }
    @Test
    public void findByFirstNameContaining() {
        List <Student> students =
                studentRepository.findByFirstNameContaining("Sh");
        System.out.println(students);
    }

    @Test
    public void findByLastNameNotNull() {
        List <Student> students =
                studentRepository.findByLastNameNotNull();
        System.out.println(students);
    }

    @Test
    public void findByGuardianName() {
        List <Student> students =
                studentRepository.findByGuardianName("Guardian Name 234");
        System.out.println(students);
    }

    @Test
    public void getStudentByEmailAddress() {
        Student student =
                studentRepository.getStudentByEmailAddress("shriraam234@example.com");
        System.out.println(student);
    }

    @Test
    public void getStudentFirstNameByEmailAddress() {
        String firstName =
                studentRepository.getStudentFirstNameByEmailAddress("shiva@example.com");
        System.out.println(firstName);
    }

    @Test
    public void getStudentByEmailAddressNative() {
        Student student =
                studentRepository.findByEmailAddress("shiva@example.com");
        System.out.println(student);
    }

    @Test
    public void updateStudentNameByEmailId() {
        int upd = studentRepository.updateStudentNameByEmailId("Shiva Kumar", "shiva@example.com");
        System.out.println("Number of rows updated: " + upd);
    }
}