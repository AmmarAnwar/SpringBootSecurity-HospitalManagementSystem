package com.springsecurity.hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springsecurity.hospitalManagement.entity.Doctor;

public interface DoctorRepository extends JpaRepository<Doctor, Long> {
}