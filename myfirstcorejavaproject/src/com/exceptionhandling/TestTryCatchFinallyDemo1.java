package com.exceptionhandling;

import java.util.Scanner;

public class TestTryCatchFinallyDemo1 {

	public static void main(String[] args) {
		System.out.println("main method started");
		Scanner sc = new Scanner(System.in);
		
		System.out.print("enter a wlecome message: ");
		String str = sc.next();
		
		try {
			System.out.println("in try");
			System.out.println(10/0);
		} catch (Exception e) {
			System.out.println("in catch");
		} finally {
			System.out.println("in finally");
			sc.close();
		}
		
		System.out.println("main method ended");

	}

}
