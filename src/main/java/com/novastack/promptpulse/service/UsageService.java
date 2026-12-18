
package com.novastack.promptpulse.service;

import java.time.LocalDateTime;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.model.LlmModel;
import com.novastack.promptpulse.model.UsageLog;

import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.repository.LlmModelRepository;
import com.novastack.promptpulse.repository.UsageLogRepository;

import java.util.List;
import com.novastack.promptpulse.dto.UsageResponse;

@Service
public class UsageService {

    private final EngineerRepository engineerRepository;
    private final LlmModelRepository modelRepository;
    private final UsageLogRepository usageLogRepository;

    public UsageService(
            EngineerRepository engineerRepository,
            LlmModelRepository modelRepository,
            UsageLogRepository usageLogRepository) {

        this.engineerRepository = engineerRepository;
        this.modelRepository = modelRepository;
        this.usageLogRepository = usageLogRepository;
    }

    @Transactional
    public UsageLog recordUsage(
            Long engineerId,
            Long modelId,
            Long inputTokens,
            Long outputTokens,
            String purpose) {

        Engineer engineer = engineerRepository.findById(engineerId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Engineer not found: " + engineerId));

        LlmModel model = modelRepository.findById(modelId)
                .orElseThrow(() ->
                    new IllegalArgumentException(
                        "Model not found: " + modelId));

        if (!Boolean.TRUE.equals(engineer.getActive())) {
            throw new IllegalArgumentException(
                    "Engineer is not active");
        }

        if (!Boolean.TRUE.equals(model.getActive())) {
            throw new IllegalArgumentException(
                    "Model is not active");
        }

        if (inputTokens == null || outputTokens == null
                || inputTokens < 0 || outputTokens < 0) {

            throw new IllegalArgumentException(
                    "Token quantities must be non-negative");
        }

        UsageLog usage = new UsageLog();

        usage.setEngineer(engineer);
        usage.setModel(model);
        usage.setInputTokens(inputTokens);
        usage.setOutputTokens(outputTokens);
        usage.setPurpose(purpose);
        usage.setUsedAt(LocalDateTime.now());

        return usageLogRepository.save(usage);
    }
    
    @Transactional(readOnly = true)
	public List<UsageResponse> getAllUsages() {

		return usageLogRepository.findAll().stream().map(this::convertToResponse).toList();
	}

	private UsageResponse convertToResponse(UsageLog usage) {

		return new UsageResponse(usage.getId(), usage.getEngineer().getId(), usage.getEngineer().getFullName(),
				usage.getModel().getId(), usage.getModel().getModelName(), usage.getInputTokens(),
				usage.getOutputTokens(), usage.getPurpose(), usage.getUsedAt());
	}

}
