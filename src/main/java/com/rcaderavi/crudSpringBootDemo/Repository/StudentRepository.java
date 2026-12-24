package com.rcaderavi.crudSpringBootDemo.Repository;

import com.rcaderavi.crudSpringBootDemo.Entity.StudentEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepository
        extends JpaRepository<StudentEntity, Long> {

}