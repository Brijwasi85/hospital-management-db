package com.jpahibernate.exampe.hospital_management_db.repository;

import com.jpahibernate.exampe.hospital_management_db.model.Ward;
import org.springframework.data.jpa.repository.JpaRepository;

public interface WardRepository extends JpaRepository<Ward,Integer> {
}
