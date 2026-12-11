package com.exceptionhandling;

public class TestTryCatchFinallyDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		try {
			System.out.println("in try !!");
		} 
		// System.out.println("Hello"); // Syntax error, insert "}" to complete ClassBody
		catch (Exception e) {
			System.out.println("in catch");
		}

	}

}
