package com.example.smartcity.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.smartcity.model.Citizen;

public interface CitizenRepository extends JpaRepository<Citizen, Long> {
}
