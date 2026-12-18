
package com.novastack.promptpulse.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.novastack.promptpulse.dto.EngineerResponse;
import com.novastack.promptpulse.model.Engineer;
import com.novastack.promptpulse.repository.EngineerRepository;
import com.novastack.promptpulse.dto.QuotaResponse;
import com.novastack.promptpulse.repository.UsageLogRepository;

@Service
public class EngineerService {

	private final EngineerRepository engineerRepository;
	private final UsageLogRepository usageLogRepository;

	public EngineerService(EngineerRepository engineerRepository, UsageLogRepository usageLogRepository) {
		this.engineerRepository = engineerRepository;
		this.usageLogRepository = usageLogRepository;

	}

	public List<EngineerResponse> getAllEngineers() {

		return engineerRepository.findAll().stream().map(this::convertToResponse).toList();
	}

	private EngineerResponse convertToResponse(Engineer engineer) {

		return new EngineerResponse(engineer.getId(), engineer.getFullName(), engineer.getTeam(),
				engineer.getMonthlyTokenLimit(), engineer.getActive());
	}

	public QuotaResponse getMonthlyQuota(Long engineerId) {

		Engineer engineer = engineerRepository.findById(engineerId)
				.orElseThrow(() -> new IllegalArgumentException("Engineer not found"));

		Long consumedTokens = usageLogRepository.calculateMonthlyTokens(engineerId);

		Long monthlyLimit = engineer.getMonthlyTokenLimit();

		Long remainingTokens = Math.max(0L, monthlyLimit - consumedTokens);

		double percentage = monthlyLimit > 0 ? (consumedTokens * 100.0) / monthlyLimit : 0.0;
		String status;

		if (percentage >= 100) {
		    status = "Quota reached";
		} else if (percentage >= 80) {
		    status = "Near limit";
		} else {
		    status = "Normal";
		}

		return new QuotaResponse(engineer.getId(), engineer.getFullName(), monthlyLimit, consumedTokens,
				remainingTokens, percentage,status);
	}

}
