
package com.novastack.promptpulse.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.service.EngineerService;
import com.fasterxml.jackson.annotation.JsonIgnore;
@RestController
@RequestMapping("/api/engineers")
public class EngineerController {

    private final EngineerService engineerService;

    public EngineerController(EngineerService engineerService) {
        this.engineerService = engineerService;
    }

    // GET: Retrieve all engineers
    @GetMapping
    public List<Engineer> getAllEngineers() {
        return engineerService.getAllEngineers();
    }

    // GET: Retrieve one engineer by ID
    @GetMapping("/{id}")
    public ResponseEntity<Engineer> getEngineerById(
            @PathVariable Long id) {

        return engineerService.getEngineerById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    // POST: Create a new engineer
    @PostMapping
    public ResponseEntity<Engineer> createEngineer(
            @RequestBody Engineer engineer) {

        Engineer savedEngineer =
                engineerService.saveEngineer(engineer);

        return ResponseEntity.status(HttpStatus.CREATED)
                .body(savedEngineer);
    }

    // PUT: Update an existing engineer
    @PutMapping("/{id}")
    public ResponseEntity<Engineer> updateEngineer(
            @PathVariable Long id,
            @RequestBody Engineer engineer) {

        return engineerService.getEngineerById(id)
                .map(existingEngineer -> {

                    existingEngineer.setFullName(
                            engineer.getFullName());

                    existingEngineer.setTeam(
                            engineer.getTeam());

                    existingEngineer.setMonthlyTokenLimit(
                            engineer.getMonthlyTokenLimit());

                    existingEngineer.setActive(
                            engineer.isActive());
                    existingEngineer.setFullName(engineer.getFullName());
                    existingEngineer.setEmail(engineer.getEmail());
                    existingEngineer.setTeam(engineer.getTeam());
                    existingEngineer.setMonthlyTokenLimit(engineer.getMonthlyTokenLimit());
                    existingEngineer.setActive(engineer.isActive());

                    Engineer updatedEngineer =
                            engineerService.saveEngineer(existingEngineer);

                    return ResponseEntity.ok(updatedEngineer);
                })
                .orElse(ResponseEntity.notFound().build());
    }

    // DELETE: Delete an engineer
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEngineer(
            @PathVariable Long id) {

        if (engineerService.getEngineerById(id).isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        engineerService.deleteEngineer(id);

        return ResponseEntity.noContent().build();
    }
    
}
