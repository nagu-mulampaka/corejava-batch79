package com.exceptionhandling;

public class TestUncheckedExceptionDemo6 {

	public static void main(String[] args) {
		System.out.println("main method started");

		int[] arr = new int[4]; // 0 1 2 3

		try {
			arr[0] = 10;
			arr[1] = 20;
			arr[2] = 30;
			arr[3] = 40;
			arr[4] = 50;
		} catch (ArrayIndexOutOfBoundsException ar) {
			System.err.println(ar.getMessage());
		}

		for (int n : arr) {
			System.out.println(n);
		}

		System.out.println("main method ended");
	}

}
