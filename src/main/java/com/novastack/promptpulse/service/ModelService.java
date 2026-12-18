
package com.novastack.promptpulse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.novastack.promptpulse.dto.ModelResponse;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.repository.LlmModelRepository;

@Service
public class ModelService {

    private final LlmModelRepository modelRepository;

    public ModelService(LlmModelRepository modelRepository) {
        this.modelRepository = modelRepository;
    }

    public List<ModelResponse> getAllModels() {

        return modelRepository.findAll()
                .stream()
                .map(this::convertToResponse)
                .toList();
    }

    private ModelResponse convertToResponse(LlmModel model) {

        return new ModelResponse(
                model.getId(),
                model.getProvider(),
                model.getModelName(),
                model.getActive()
        );
    }
}
