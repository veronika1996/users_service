package com.user_service.dto;

import com.user_service.enums.ActivityLevel;
import com.user_service.enums.Gender;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class UserRegistrationDTO {

    @NotEmpty(message = "Korisničko ime ne može biti prazno!")
    private String username;

    @NotEmpty(message = "Lozinka ne može biti prazna!")
    private String password;

    @NotNull(message = "Visina ne može prazna!")
    @Positive(message = "Visina mora biti pozitivna vrednost!")
    private Integer height;

    @NotNull(message = "Trenutna težina ne može biti prazna!")
    @Positive(message = "Trenutna težina mora biti pozitivna vrednost!")
    private Integer currentWeight;

  @NotNull(message = "Ciljana težina ne može biti prazna!")
  @Positive(message = "Ciljana težina mora biti pozitivna vrednost!")
  private Integer targetWeight;

    private ActivityLevel activityLevel;

    private Gender gender;

    @NotNull(message = "Godine ne mogu biti prazne!")
    @Positive(message = "Godine moraju biti pozitivna vrednost!")
    private Integer yearsOld;

    private Integer targetCalories;

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public Integer getHeight() {
        return height;
    }

    public void setHeight(Integer height) {
        this.height = height;
    }

    public Integer getCurrentWeight() {
        return currentWeight;
    }

    public void setCurrentWeight(Integer currentWeight) {
        this.currentWeight = currentWeight;
    }

    public Integer getTargetWeight() {
        return targetWeight;
    }

    public void setTargetWeight(Integer targetWeight) {
        this.targetWeight = targetWeight;
    }

    public Integer getTargetCalories() {
        return targetCalories;
    }

    public void setTargetCalories(Integer targetCalories) {
        this.targetCalories = targetCalories;
    }

    public ActivityLevel getActivityLevel() {
        return activityLevel;
    }

    public void setActivityLevel(ActivityLevel activityLevel) {
        this.activityLevel = activityLevel;
    }

    public Gender getGender() {
        return gender;
    }

    public void setGender(Gender gender) {
        this.gender = gender;
    }

    public Integer getYearsOld() {
        return yearsOld;
    }

    public void setYearsOld(Integer yearsOld) {
        this.yearsOld = yearsOld;
    }
}
