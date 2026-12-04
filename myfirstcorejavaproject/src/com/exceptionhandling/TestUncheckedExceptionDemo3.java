package com.exceptionhandling;

public class TestUncheckedExceptionDemo3 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		String str1 = "Mulampaka Nagu";
		System.out.println(str1.length()); // 14
		
		String str2 = "null";
		System.out.println(str2.length()); // 4
		
		// Null pointer access: The variable str3 can only be null at this location
		// Exception : NullPointerException
		try {
			String str3 = null;
			System.out.println(str3.length()); // null dot any operation is NullPointerException
		} catch (NullPointerException e) {
			// e.printStackTrace();
			System.err.println(e.getMessage());
		}
		
		System.out.println("main method ended");
		System.out.println("main method ended");
		System.out.println("main method ended");
	}

}
