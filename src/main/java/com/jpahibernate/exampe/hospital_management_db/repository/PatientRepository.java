package com.jpahibernate.exampe.hospital_management_db.repository;

import com.jpahibernate.exampe.hospital_management_db.model.Doctor;
import com.jpahibernate.exampe.hospital_management_db.model.Patient;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PatientRepository extends JpaRepository<Patient,Integer> {
}
