package com.exceptionhandling;

import java.util.Scanner;

public class TestUncheckedExceptionDemo4 {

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
		 catch (ArithmeticException e) {
			System.err.println("In Catch of AE");
		} catch (NullPointerException e) {
			System.err.println("In Catch of NPE");
		} catch (Exception ne) {
		    System.err.println("In catch of NE");
		}
		
		// Unreachable catch block for ArithmeticException. It is already handled by the catch block for Exception
		// Note : Parent Exception Must be End.
		
	}

}
