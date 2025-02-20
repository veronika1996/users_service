package com.user_service.entity;


import com.user_service.enums.ActivityLevel;
import com.user_service.enums.Gender;
import jakarta.persistence.*;

@Entity
@Table(name = "app_user")
public class UserEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String username;
    private String password;
    private Integer height;
    private Integer currentWeight;
    private Integer targetWeight;
    private Integer targetCalories;
    private Integer yearsOld;
    private ActivityLevel activityLevel;
    private Gender gender;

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

    public void setHeight(Integer height) {
        this.height = height;
    }

    public void setCurrentWeight(Integer currentWeight) {
        this.currentWeight = currentWeight;
    }

    public void setTargetWeight(Integer targetWeight) {
        this.targetWeight = targetWeight;
    }

    public void setTargetCalories(Integer targetCalories) {
        this.targetCalories = targetCalories;
    }

    public void setYearsOld(Integer yearsOld) {
        this.yearsOld = yearsOld;
    }

    public void setActivityLevel(ActivityLevel activityLevel) {
        this.activityLevel = activityLevel;
    }

  public Integer getTargetCalories() {
    return targetCalories;
  }

  public void setGender(Gender gender) {
        this.gender = gender;
    }

}