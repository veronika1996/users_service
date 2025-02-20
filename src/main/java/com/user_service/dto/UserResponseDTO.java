package com.user_service.dto;

public class UserResponseDTO {

    private Integer targetCalories;
    private String username;

    public String getUsername() {
        return username;
    }

    public Integer getTargetCalories() {
        return targetCalories;
    }

    public UserResponseDTO(Integer targetCalories, String username) {
        this.targetCalories = targetCalories;
        this.username = username;
    }
    
}
