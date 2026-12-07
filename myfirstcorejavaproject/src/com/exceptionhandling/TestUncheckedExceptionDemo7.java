package com.exceptionhandling;

public class TestUncheckedExceptionDemo7 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		try {
			int a = 100;
			int b = 2;
			int c = a / b;
			
			String str = "Java is simple";
			System.out.println(str.charAt(c));
		} catch (StringIndexOutOfBoundsException e) {
			System.out.println(e.getMessage());
		}
		
		System.out.println("main method ended");

	}

}
