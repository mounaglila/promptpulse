
package com.novastack.promptpulse.service;

import java.util.List;
import java.util.Optional;

import com.novastack.promptpulse.model.Engineer;

public interface EngineerService {

    // Retrieve all engineers
    List<Engineer> getAllEngineers();

    // Retrieve one engineer by ID
    Optional<Engineer> getEngineerById(Long id);

    // Add or update an engineer
    Engineer saveEngineer(Engineer engineer);

    // Delete an engineer
    void deleteEngineer(Long id);
}
