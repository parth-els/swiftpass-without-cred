package com.swiftpass.app.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;


@Entity
public class Users {

    @Id
	@GeneratedValue(strategy = GenerationType.AUTO)
    private int userId;
    private String userName;
    private String userPhoneNumber;
    private String userCity;
    private int userAge;
    private String userRole;

    public Users(int userId, String userName, String userPhoneNumber, String userCity, int userAge, String userRole) {
        this.userId = userId;
        this.userName = userName;
        this.userPhoneNumber = userPhoneNumber;
        this.userCity = userCity;
        this.userAge = userAge;
        this.userRole = userRole;
    }

    public Users() {
    }

    public int getUserId() {
        return userId;
    }

    public void setUserId(int userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserPhoneNumber() {
        return userPhoneNumber;
    }

    public void setUserPhoneNumber(String userPhoneNumber) {
        this.userPhoneNumber = userPhoneNumber;
    }

    public String getUserCity() {
        return userCity;
    }

    public void setUserCity(String userCity) {
        this.userCity = userCity;
    }

    public int getUserAge() {
        return userAge;
    }

    public void setUserAge(int userAge) {
        this.userAge = userAge;
    }

    public String getUserRole() {
        return userRole;
    }

    public void setUserRole(String userRole) {
        this.userRole = userRole;
    }

    @Override
    public String toString() {
        return "Users [userId=" + userId + ", userName=" + userName + ", userPhoneNumber=" + userPhoneNumber
                + ", userCity=" + userCity + ", userAge=" + userAge + ", userRole=" + userRole + "]";
    }
    
    
    
}
