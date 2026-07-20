package com.springsecurity.hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springsecurity.hospitalManagement.entity.Insurance;

public interface InsuranceRepository extends JpaRepository<Insurance, Long> {
}