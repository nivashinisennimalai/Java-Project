package com.example.canteen.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.example.canteen.model.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {
}
