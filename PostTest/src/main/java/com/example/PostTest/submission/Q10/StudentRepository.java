package com.example.PostTest.submission.Q10;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student, Long> {

    List<Student> findByCity(String city);

    List<Student> findByNameAndCity(String name, String city);

    List<Student> findByEmailContaining(String keyword);

    long countByCity(String city);
}

