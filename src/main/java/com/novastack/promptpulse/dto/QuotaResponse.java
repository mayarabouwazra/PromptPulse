
package com.novastack.promptpulse.dto;

public class QuotaResponse {

    private Long engineerId;
    private String engineerName;
    private Long monthlyTokenLimit;
    private Long consumedTokens;
    private Long remainingTokens;
    private double usagePercentage;
    private String status;

    public QuotaResponse() {
    }

    public QuotaResponse(Long engineerId, String engineerName,
            Long monthlyTokenLimit, Long consumedTokens,
            Long remainingTokens, double usagePercentage,String status) {

        this.engineerId = engineerId;
        this.engineerName = engineerName;
        this.monthlyTokenLimit = monthlyTokenLimit;
        this.consumedTokens = consumedTokens;
        this.remainingTokens = remainingTokens;
        this.usagePercentage = usagePercentage;
        this.status = status;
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

    public Long getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }

    public void setMonthlyTokenLimit(Long monthlyTokenLimit) {
        this.monthlyTokenLimit = monthlyTokenLimit;
    }

    public Long getConsumedTokens() {
        return consumedTokens;
    }

    public void setConsumedTokens(Long consumedTokens) {
        this.consumedTokens = consumedTokens;
    }

    public Long getRemainingTokens() {
        return remainingTokens;
    }

    public void setRemainingTokens(Long remainingTokens) {
        this.remainingTokens = remainingTokens;
    }

    public double getUsagePercentage() {
        return usagePercentage;
    }

    public void setUsagePercentage(double usagePercentage) {
        this.usagePercentage = usagePercentage;
    }
    
    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
    
    
    
}
