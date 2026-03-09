package com.example.demo_camunda.repository;

import com.example.demo_camunda.entity.OffRequest;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OffRequestRepository extends JpaRepository<OffRequest, Long> {
}
