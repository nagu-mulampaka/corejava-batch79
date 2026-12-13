package com.exceptionhandling;

import java.util.Scanner;

public class TestCustomExceptionDemo1 {

	public static void main(String[] args) {
		try (Scanner scanner = new Scanner(System.in)) {
			System.out.print("Enter your age: ");
			int age = scanner.nextInt();
			
			if(age > 18) {
				System.out.println("You are Eligible for Voting and Driving");
			} else {
				throw new NaguException("Sorry Your not Eligible for Voting and Driving");
			}
		}

	}

}
