package com.jpahibernate.exampe.hospital_management_db.controller;


import com.jpahibernate.exampe.hospital_management_db.model.Doctor;
import com.jpahibernate.exampe.hospital_management_db.service.DoctorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/doctor/apis")
public class DoctorController {

    @Autowired
    DoctorService doctorService;

    @PostMapping("/save")
    public  String saveDoctor(@RequestBody  Doctor doctor){
        String response=doctorService.saveDoctor(doctor);
        return response;

    }
    @GetMapping("/findById/{id}")
    public Doctor findBYId(@PathVariable  int id){
        Doctor doctor=doctorService.getDoctorById(id);
        return doctor;
    }

    @GetMapping("/findAll")
    public List<Doctor> findAllDoctor(){
        List<Doctor> Doctorlist= doctorService.findAllDoctor();
        return Doctorlist;
    }

    @DeleteMapping("/delete/{id}")
    public  String DeleteDoctorId(@PathVariable  int id){
       String response= doctorService.DeleteDoctorId(id);
       return response;
    }

    @PutMapping("/update/{id}")
    public String updateBYPut(@PathVariable int id,@RequestBody Doctor newRequest){
        String response=doctorService.updateDataByPut(id,newRequest);
        return response;

    }


}
