

package com.example.Backend.repository;

import com.example.Backend.model.Job;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface JobRepository extends JpaRepository<Job, Long> {
    // This must be an INTERFACE, not a CLASS
}