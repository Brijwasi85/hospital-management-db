package com.jpahibernate.exampe.hospital_management_db.controller;

import com.jpahibernate.exampe.hospital_management_db.model.Ward;
import com.jpahibernate.exampe.hospital_management_db.service.WardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/ward/apis")
public class WardController {

    @Autowired
    WardService wardService;

    // Save Ward
    @PostMapping("/save")
    public String saveWard(@RequestBody Ward ward) {
        String response = wardService.saveWard(ward);
        return response;
    }

    // Find Ward by ID
    @GetMapping("/findById/{id}")
    public Ward findById(@PathVariable int id) {
        Ward ward = wardService.getWardById(id);
        return ward;
    }

    // Find All Wards
    @GetMapping("/findAll")
    public List<Ward> findAllWards() {
        List<Ward> wardList = wardService.findAllWards();
        return wardList;
    }

    // Delete Ward by ID
    @DeleteMapping("/delete/{id}")
    public String deleteWardById(@PathVariable int id) {
        String response = wardService.deleteWardById(id);
        return response;
    }

    // Update Ward by PUT
    @PutMapping("/update/{id}")
    public String updateByPut(@PathVariable int id, @RequestBody Ward newWard) {
        String response = wardService.updateWardByPut(id, newWard);
        return response;
    }
}

