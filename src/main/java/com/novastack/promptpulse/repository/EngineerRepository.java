
package com.novastack.promptpulse.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.novastack.promptpulse.model.Engineer;

@Repository
public interface EngineerRepository extends JpaRepository<Engineer, Long> {

}
