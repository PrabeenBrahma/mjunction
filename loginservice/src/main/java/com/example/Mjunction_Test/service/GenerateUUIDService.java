package com.example.Mjunction_Test.service;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;

import org.springframework.stereotype.Service;

@Service
public class GenerateUUIDService {
	
	public String generateGUID(String notificationId, String jwtToken) {
		String combinedString = notificationId + jwtToken;
		String hashedString = hashString(combinedString);
		return convertToGUID(hashedString);
	}

	private String hashString(String input) {
		try {
			MessageDigest digest = MessageDigest.getInstance("SHA-256");
			byte[] hash = digest.digest(input.getBytes());
			StringBuilder hexString = new StringBuilder();

			for (byte b : hash) {
				String hex = Integer.toHexString(0xff & b);
				if (hex.length() == 1)
					hexString.append('0');
				hexString.append(hex);
			}
			return hexString.toString();
		} catch (NoSuchAlgorithmException e) {
			e.printStackTrace();
			return null;
		}
	}

	private String convertToGUID(String input) {
		UUID uuid = UUID.nameUUIDFromBytes(input.getBytes());
		return uuid.toString();
	}
}
