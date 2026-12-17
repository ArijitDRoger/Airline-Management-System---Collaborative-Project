package com.airline.airlinemanagementsystem2.repository;

import com.airline.airlinemanagementsystem2.entity.Addon;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AddonRepository extends JpaRepository<Addon, Long> {
}
