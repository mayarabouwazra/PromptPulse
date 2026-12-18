
package com.novastack.promptpulse.dto;

import java.time.LocalDateTime;

public class UsageResponse {

    private Long id;
    private Long engineerId;
    private String engineerName;
    private Long modelId;
    private String modelName;
    private Long inputTokens;
    private Long outputTokens;
    private String purpose;
    private LocalDateTime usedAt;

    public UsageResponse() {
    }

    public UsageResponse(Long id, Long engineerId, String engineerName,
            Long modelId, String modelName, Long inputTokens,
            Long outputTokens, String purpose, LocalDateTime usedAt) {

        this.id = id;
        this.engineerId = engineerId;
        this.engineerName = engineerName;
        this.modelId = modelId;
        this.modelName = modelName;
        this.inputTokens = inputTokens;
        this.outputTokens = outputTokens;
        this.purpose = purpose;
        this.usedAt = usedAt;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getEngineerId() {
        return engineerId;
    }

    public void setEngineerId(Long engineerId) {
        this.engineerId = engineerId;
    }

    public String getEngineerName() {
        return engineerName;
    }

    public void setEngineerName(String engineerName) {
        this.engineerName = engineerName;
    }

    public Long getModelId() {
        return modelId;
    }

    public void setModelId(Long modelId) {
        this.modelId = modelId;
    }

    public String getModelName() {
        return modelName;
    }

    public void setModelName(String modelName) {
        this.modelName = modelName;
    }

    public Long getInputTokens() {
        return inputTokens;
    }

    public void setInputTokens(Long inputTokens) {
        this.inputTokens = inputTokens;
    }

    public Long getOutputTokens() {
        return outputTokens;
    }

    public void setOutputTokens(Long outputTokens) {
        this.outputTokens = outputTokens;
    }

    public String getPurpose() {
        return purpose;
    }

    public void setPurpose(String purpose) {
        this.purpose = purpose;
    }

    public LocalDateTime getUsedAt() {
        return usedAt;
    }

    public void setUsedAt(LocalDateTime usedAt) {
        this.usedAt = usedAt;
    }
}
