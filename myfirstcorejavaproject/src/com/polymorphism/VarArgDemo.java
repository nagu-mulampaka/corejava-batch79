package com.polymorphism;

public class VarArgDemo {

	public static void main(String[] args) {
		System.out.println("main method started");

		addition("i", 10);
		addition("i, j", 10, 20);
		addition("i, j, k", 10, 20, 30);
		addition("i, j, k, l", 10, 20, 30, 40);
		addition("i, j, k, l, m", 10, 20, 30, 40, 50);
		addition("i, j, k, l, m, n", 10, 20, 30, 40, 50, 60);
		addition("i, j, k, l, m, n, o", 10, 20, 30, 40, 50, 60, 70);
		addition("i, j, k, l, m, n, o, p", 10, 20, 30, 40, 50, 60, 70, 80);
		addition("i, j, k, l, m, n, o, p, q", 10, 20, 30, 40, 50, 60, 70, 80, 90);
		addition("i, j, k, l, m, n, o, p, q, r", 10, 20, 30, 40, 50, 60, 70, 80, 90, 100);

	}

	// var-arg method
	// var-arg must be the last parameter.
	private static void addition(String name, int... values) {
		int sum = 0;
		for (int n : values) {
			sum = sum + n;
		}
		System.out.println(name + " sum is: " + sum);
	}

}
