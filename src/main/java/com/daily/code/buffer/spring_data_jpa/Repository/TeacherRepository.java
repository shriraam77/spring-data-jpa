package com.daily.code.buffer.spring_data_jpa.Repository;

import com.daily.code.buffer.spring_data_jpa.Entity.Teacher;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TeacherRepository extends JpaRepository<Teacher, Long> {

}
