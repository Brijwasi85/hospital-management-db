package com.jpahibernate.exampe.hospital_management_db.service;

import com.jpahibernate.exampe.hospital_management_db.model.Patient;
import com.jpahibernate.exampe.hospital_management_db.repository.PatientRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PatientService {


    @Autowired
    PatientRepository patientRepository;


    public String savePatient(Patient patient) {
        patientRepository.save(patient);
        return "Patient save success";
    }

    public Patient getPatientById(int id){
        Optional<Patient> optionalPatient = patientRepository.findById(id);

        if(optionalPatient.isPresent()){
            return optionalPatient.get();
        } else {
            return null; // or throw an exception if you prefer
        }
    }

    public List<Patient> getAllPatient(){
        List<Patient> patientList=patientRepository.findAll();
        return patientList;

    }
    public String DeleteBYId(int id){
        patientRepository.deleteById(id);
        return "Delete Successfully";
    }

    public  String UpdateByPut(int id, Patient NewRequest){
        Patient exitpatient=getPatientById(id);

        if(exitpatient!=null){
            patientRepository.save(NewRequest);
            return "Upadte Success";
        }
        else{
            return "Not found";
        }

    }





}
