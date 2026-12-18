package com.novastack.promptpulse.controller;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

import com.novastack.promptpulse.dto.UsageRequest;
import com.novastack.promptpulse.dto.UsageResponse;
import com.novastack.promptpulse.model.UsageLog;
import com.novastack.promptpulse.service.UsageService;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/usages")
public class UsageController {
	private final UsageService usageService;

	public UsageController(UsageService usageService) {
		this.usageService = usageService;
	}

	@GetMapping
	public List<UsageResponse> getAll() {
		return usageService.getAllUsages();
	}

	@PostMapping
	public ResponseEntity<UsageResponse> recordUsage(@RequestBody UsageRequest request) {

		UsageLog savedUsage = usageService.recordUsage(request.getEngineerId(), request.getModelId(),
				request.getInputTokens(), request.getOutputTokens(), request.getPurpose());

		UsageResponse response = new UsageResponse(savedUsage.getId(), savedUsage.getEngineer().getId(),
				savedUsage.getEngineer().getFullName(), savedUsage.getModel().getId(),
				savedUsage.getModel().getModelName(), savedUsage.getInputTokens(), savedUsage.getOutputTokens(),
				savedUsage.getPurpose(), savedUsage.getUsedAt());

		return ResponseEntity.status(HttpStatus.CREATED).body(response);	}

}