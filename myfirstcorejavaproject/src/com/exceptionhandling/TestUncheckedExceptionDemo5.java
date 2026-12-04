package com.exceptionhandling;

import java.util.Scanner;

public class TestUncheckedExceptionDemo5 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		System.out.print("enter a number: ");
		int a = scanner.nextInt();

		System.out.print("enter another number: ");
		int b = scanner.nextInt();

		String name = null;

		try {
			System.out.println("In Try");
			System.out.println(a / b);
			System.out.println(name.toCharArray());
		}
		 catch (ArithmeticException | NullPointerException e) {
			System.err.println("In Catch of AE or NPE");
		} catch (Exception ne) {
		    System.err.println("In catch of NE");
		}
		
		
	}

}
