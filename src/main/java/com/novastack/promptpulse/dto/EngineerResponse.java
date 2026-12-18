package com.novastack.promptpulse.dto;

public class EngineerResponse {

    private Long id;
    private String fullName;
    private String team;
    private Long monthlyTokenLimit;
    private Boolean active;

    public EngineerResponse() {
    }

    public EngineerResponse(Long id, String fullName,
            String team, Long monthlyTokenLimit, Boolean active) {
        this.id = id;
        this.fullName = fullName;
        this.team = team;
        this.monthlyTokenLimit = monthlyTokenLimit;
        this.active = active;
    }

    public Long getId() {
        return id;
    }

    public String getFullName() {
        return fullName;
    }

    public String getTeam() {
        return team;
    }

    public Long getMonthlyTokenLimit() {
        return monthlyTokenLimit;
    }

    public Boolean getActive() {
        return active;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public void setFullName(String fullName) {
        this.fullName = fullName;
    }

    public void setTeam(String team) {
        this.team = team;
    }

    public void setMonthlyTokenLimit(Long monthlyTokenLimit) {
        this.monthlyTokenLimit = monthlyTokenLimit;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }
}
