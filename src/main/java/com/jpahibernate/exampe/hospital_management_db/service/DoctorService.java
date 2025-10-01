package com.jpahibernate.exampe.hospital_management_db.service;

import com.jpahibernate.exampe.hospital_management_db.model.Doctor;
import com.jpahibernate.exampe.hospital_management_db.repository.DoctorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class DoctorService {

    @Autowired
    DoctorRepository doctorRepository;

    public  String saveDoctor(Doctor doctor){
        doctorRepository.save(doctor);
        return "Doctor Save Successfully";

    }
    public Doctor getDoctorById(int id){
        Optional<Doctor> OptionalDoctor =doctorRepository.findById(id);

        if(OptionalDoctor.isPresent()){
            return OptionalDoctor.get();
        }
        else{
            return null;
        }
    }

    public List<Doctor> findAllDoctor(){
        List<Doctor> Doctorlist =doctorRepository.findAll();
        return Doctorlist;
    }

    public String DeleteDoctorId(int id){
        doctorRepository.deleteById(id);
        return "Delete Succesfully";
    }

    public String updateDataByPut(int id, Doctor NewRequest) {
        Doctor exitDoctor = getDoctorById(id);

        if (exitDoctor != null) {
            doctorRepository.save(NewRequest);
            return  "Update Succesfull";
        } else {
            return "Not found";
        }
    }

}

