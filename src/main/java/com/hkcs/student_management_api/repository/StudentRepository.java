package com.hkcs.student_management_api.repository;

import com.hkcs.student_management_api.model.Student;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface StudentRepository
        extends MongoRepository<Student, String> {
}