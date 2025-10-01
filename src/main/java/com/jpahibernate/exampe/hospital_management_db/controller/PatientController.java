package com.jpahibernate.exampe.hospital_management_db.controller;


import com.jpahibernate.exampe.hospital_management_db.model.Patient;
import com.jpahibernate.exampe.hospital_management_db.service.PatientService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/patient/apis")
public class PatientController {

    @Autowired
    PatientService patientService;

    @PostMapping("/save")
    public String  savePatient(@RequestBody Patient patient){
       String res= patientService.savePatient(patient);
       return res;
    }

    @GetMapping("/findById/{id}")
    public Patient getPatientById(@PathVariable  int id){
        Patient patient =patientService.getPatientById(id);
        return patient;
    }
    @GetMapping("/findAll")
    public List getAllPatient(){
        List<Patient> res=patientService.getAllPatient();
        return res;

    }

    @DeleteMapping("/Delete/{id}")
    public String DeleteById(@PathVariable int id){
        String res=patientService.DeleteBYId(id);
        return res;

    }
@PutMapping("/update/{id}")
    public String UpdateByPut(@PathVariable  int id, @RequestBody Patient NewRequest){
        String res=patientService.UpdateByPut(id,NewRequest);
        return res;
}




}
