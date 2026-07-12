package com.vishal_learning.crud_practice.repository;
import com.vishal_learning.crud_practice.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository extends JpaRepository<Student,Long>
{

}
