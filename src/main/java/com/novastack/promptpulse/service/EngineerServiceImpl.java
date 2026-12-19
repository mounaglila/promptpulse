
package com.novastack.promptpulse.service;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.repository.EngineerRepository;

@Service
public class EngineerServiceImpl implements EngineerService {

    private final EngineerRepository engineerRepository;

    // Constructor injection
    public EngineerServiceImpl(EngineerRepository engineerRepository) {
        this.engineerRepository = engineerRepository;
    }

    @Override
    public List<Engineer> getAllEngineers() {
        return engineerRepository.findAll();
    }

    @Override
    public Optional<Engineer> getEngineerById(Long id) {
        return engineerRepository.findById(id);
    }

    @Override
    public Engineer saveEngineer(Engineer engineer) {
        return engineerRepository.save(engineer);
    }

    @Override
    public void deleteEngineer(Long id) {
        engineerRepository.deleteById(id);
    }
}
