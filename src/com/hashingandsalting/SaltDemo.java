package com.hashingandsalting;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.Arrays;
import java.util.HexFormat;

public class SaltDemo {

	public static void main(String[] args) throws NoSuchAlgorithmException {

		String pwd="Reshma@123";
		
		/*
		 * SecureRandom is a Java class from java.security.
		 * It generates cryptographically strong random values.
		 * We use it to generate a unique salt.
		 */
		
		SecureRandom random=new SecureRandom();
		
		byte[] salt=new byte[16];
		
		/*
		 * This fills the salt array with random bytes.
		 */
		
		random.nextBytes(salt);
		
		MessageDigest md=MessageDigest.getInstance("SHA-256");
		
		//supplying the salt first.
		md.update(salt);
		
		byte[] hashBytes= md.digest(pwd.getBytes());
		
		String hash= HexFormat.of().formatHex(hashBytes);
		
		System.out.println("Pwd: "+pwd);
		System.out.println(hash);
		
		//Same Password different hash code
		/*
		 * Pwd: Reshma@123
		 * cd824f36d6c01d6f800567c765706604fee3c72ecaaca46846fc4ce89b890758
		 */
		
		/*
		 * Pwd: Reshma@123
		 * 9e802671bd2924e7f10fa7cc9e3a077d01372a08933da68cbcf73d33bec4da02
		 */
		
	}

}

