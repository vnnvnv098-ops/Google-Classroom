package com.spring.service;

import java.time.LocalDateTime;

import com.spring.dto.UserDTO;

public interface UserService {

	public String register(UserDTO dto);

	public UserDTO login(String email, String password);

	public boolean verifyAndCompleteRegistration(
	        String pendingId, String otp);

	public LocalDateTime getPendingRegistrationExpiry(
	        String pendingId);
	
	String sendPasswordResetOTP(String email);
	String verifyPasswordResetOTP(String email, String otp);
	boolean resetPassword(String userId, String newPassword);
}