package com.exceptionhandling;

import java.util.Scanner;

public class TestThrowDemo1 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("main method started");

		System.out.print("Enter a number: ");
		int a = sc.nextInt();

		System.out.print("Enter b number: ");
		int b = sc.nextInt();

		if(b != 0) {
			System.out.println(a / b);
		} else {
			throw new ArithmeticException("Don't Divided by Zero");
		}
		
		System.out.println("main method ended");
	}

}
