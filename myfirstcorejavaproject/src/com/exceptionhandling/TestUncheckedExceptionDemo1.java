package com.exceptionhandling;

import java.util.InputMismatchException;
import java.util.Scanner;

// whenever we use only try then will get Compile Time error like below.
// Syntax error, insert "Finally" to complete TryStatement
public class TestUncheckedExceptionDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner scanner = new Scanner(System.in);

		try {
			System.out.print("Enter a number here: ");
			int a = scanner.nextInt();

			System.out.print("Enter b number here: ");
			int b = scanner.nextInt();

			System.out.println(a / b);
		} catch (ArithmeticException e) {
			System.err.println("in catch of AE");
			e.printStackTrace();
		} catch (InputMismatchException e) {
			System.err.println("in catch of IME");
			e.printStackTrace();
		}

		System.out.println("Good Morning !!");
		System.out.println("Have a nice day !!");
		System.out.println("All the best !!");
		
		scanner.close();
	}

}
