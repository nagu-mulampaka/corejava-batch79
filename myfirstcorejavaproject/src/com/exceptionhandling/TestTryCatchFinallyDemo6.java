package com.exceptionhandling;

public class TestTryCatchFinallyDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started");

		try {
			System.out.println("in try 1 !!");
			System.out.println(10 / 0);
			try {
				System.out.println("in try 2 !!");
			} catch (Exception e) {
				System.out.println("in catch 2");
			}
		} catch (Exception e) {
			System.out.println("in catch 1 !!");
		}

		System.out.println("main method ended");

	}

}
