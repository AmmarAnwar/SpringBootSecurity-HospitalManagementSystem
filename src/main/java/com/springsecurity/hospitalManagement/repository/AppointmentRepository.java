package com.springsecurity.hospitalManagement.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.springsecurity.hospitalManagement.entity.Appointment;

public interface AppointmentRepository extends JpaRepository<Appointment, Long> {
}