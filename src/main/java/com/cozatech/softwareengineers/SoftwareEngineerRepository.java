package com.cozatech.softwareengineers;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SoftwareEngineerRepository extends
        JpaRepository<SoftwareEngineerEntity, Integer> {
}