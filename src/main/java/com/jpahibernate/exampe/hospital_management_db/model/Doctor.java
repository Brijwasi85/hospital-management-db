package com.jpahibernate.exampe.hospital_management_db.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name="doctor")
public class Doctor {

    @Id
    @Column(name="id")
    private int id;

    @Column(name="doctor_name", nullable = false)
    private String name;

    @Column(name="email", nullable = false, unique = true)
    private  String email;

    @Column(name="specialization", nullable = false)
    private String specialization;

    @Column(name="dob", nullable = false)
    private  String dob;

    @Column(name="mobile_no", nullable = false, unique = true) // unique=true - it cannot contain duplicated value
    private String mobile;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSpecialization() {
        return specialization;
    }

    public void setSpecialization(String specialization) {
        this.specialization = specialization;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }
}
