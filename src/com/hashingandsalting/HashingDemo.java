package com.hashingandsalting;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.HexFormat;

public class HashingDemo {

	public static void main(String[] args) throws NoSuchAlgorithmException {

		String pwd="Reshma@123";
		
		//Returns a MessageDigest object that implements the specified digest algorithm.
		//getInstance("SHA-256"):	Selects SHA-256 algorithm
		MessageDigest md=MessageDigest.getInstance("SHA-256");
		
		//Your hash is currently stored as a byte array.
		//pwd.getBytes():	Converts String into bytes
		//digest(): Generates the hash
		byte[] hashBytes= md.digest(pwd.getBytes());
		
		//HexFormat converts those bytes into a readable hexadecimal String.
		//HexFormat.of()	:	Creates a hexadecimal formatter
		//formatHex()	Converts byte array into hexadecimal String
		String hash= HexFormat.of().formatHex(hashBytes);
		
		
		/*System.out.println(hashBytes);//[B@13221655
		
		//[124, -96, -4, 94, -5, -54, 124, -20, 3, 118, 68, 34, -70, -11, -119, 58, -41, 36, 25, 72, 112, 93, -77, -43, -32, -52, -51, -60, -121, 119, -28, 91]
		System.out.println(Arrays.toString(hashBytes));*/
		
		System.out.println("Original Password: "+pwd );//Reshma@123
		
		System.out.println("Hash Code: "+hash);
		// 7ca0fc5efbca7cec03764422baf5893ad7241948705db3d5e0cccdc48777e45b
		
	}

}
