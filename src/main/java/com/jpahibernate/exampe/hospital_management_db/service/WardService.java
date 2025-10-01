package com.jpahibernate.exampe.hospital_management_db.service;

import com.jpahibernate.exampe.hospital_management_db.model.Ward;
import com.jpahibernate.exampe.hospital_management_db.repository.WardRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class WardService {

    @Autowired
    WardRepository wardRepository;

    // Save Ward
    public String saveWard(Ward ward) {
        wardRepository.save(ward);
        return "Ward Saved Successfully";
    }

    // Get Ward by ID
    public Ward getWardById(int id) {
        Optional<Ward> optionalWard = wardRepository.findById(id);
        if (optionalWard.isPresent()) {
            return optionalWard.get();
        } else {
            return null;
        }
    }

    // Get All Wards
    public List<Ward> findAllWards() {
        return wardRepository.findAll();
    }

    // Delete Ward by ID
    public String deleteWardById(int id) {
        if (wardRepository.existsById(id)) {
            wardRepository.deleteById(id);
            return "Ward Deleted Successfully";
        } else {
            return "Ward Not Found";
        }
    }

    // Update Ward by PUT
    public String updateWardByPut(int id, Ward newWard) {
        Ward existingWard = getWardById(id);

        if (existingWard != null) {
            newWard.setId(id); // ensure same ID before updating
            wardRepository.save(newWard);
            return "Ward Updated Successfully";
        } else {
            return "Ward Not Found";
        }
    }
}

