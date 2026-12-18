package com.daily.code.buffer.spring_data_jpa.Repository;

import com.daily.code.buffer.spring_data_jpa.Entity.CourseMaterial;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseMaterialRepository extends JpaRepository<CourseMaterial, Long> {
}
