package com.polymorphism;

import java.util.Scanner;

// write a program to print of Triangle, Rectangle, Circle !!
public class TestPolymorphismDemo5 {

	void main(String[] args) {
		Scanner scanner = new Scanner(System.in);

		// find Triangle logic
		System.out.print("Enter a Base: ");
		double base = scanner.nextDouble();
		System.out.print("Enter a Height: ");
		double height = scanner.nextDouble();
		double Triangle = findArea(base, height);
		System.out.println("Triangle Area: " + Triangle);
		System.out.println("******************************");
		
		// find Circle logic
		System.out.print("Enter Radius Here: ");
		double radius = scanner.nextDouble();
		System.out.println("Circle Area: " + findArea(radius));
		System.out.println("");
		
		scanner.close();

	}

	double findArea(double base, double height) {
		return 0.5 * base * height;
	}
	
	double findArea(double raius) {
		return Math.PI * raius * raius;
	}

}
