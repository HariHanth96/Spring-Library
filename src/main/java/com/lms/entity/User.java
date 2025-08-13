package com.lms.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "users")
public class User {
	
	@Id@GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "user_id")
    private Integer userId;

    private String name;

    private String password;

    @Column(name = "mobile_number")
    private String mobileNumber;

    private String gmail;

    @Column(name = "user_type")
    private String userType;
    
    @Column(nullable = false)
	private String role; // e.g., "ROLE_ADMIN", "ROLE_USER"
	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getPassword() {
		return password;
	}

	public void setPassword(String password) {
		this.password = password;
	}

	public String getMobileNumber() {
		return mobileNumber;
	}

	public void setMobileNumber(String mobileNumber) {
		this.mobileNumber = mobileNumber;
	}

	public String getGmail() {
		return gmail;
	}

	public void setGmail(String email) {
		this.gmail = email;
	}

	public String getUserType() {
		return userType;
	}

	public void setUserType(String userType) {
		this.userType = userType;
	}

	public String getRole() {
		return role;
	}

	public void setRole(String role) {
		this.role = role;
	}
	
    
}