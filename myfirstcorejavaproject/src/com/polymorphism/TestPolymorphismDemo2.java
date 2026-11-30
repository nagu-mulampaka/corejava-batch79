package com.polymorphism;

public class TestPolymorphismDemo2 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		// byte --> short --> int --> long --> float --> double => Auto-Promotion
		// char --> int 
		// int --> char
		TestPolymorphismDemo2 demo2 = new TestPolymorphismDemo2();
		demo2.add();
		demo2.add(10);
		demo2.add(100); // int cannot converted character while calling methods
		
		demo2.add('A'); // char can convert to int

	}
	
	void add() {
		System.out.println("no-arg add method called");
	}
	
//	void add(int a) {
//		System.out.println("one-arg int add method called");
//	}
	
//	void add(long a) {
//		System.out.println("one-arg long add method called");
//	}
	
	void add(double a) {
		System.out.println("one-arg double add method called");
	}
	
//	void add(char a) {
//		System.out.println("one-arg char add method called");
//	}
	
//	void add(float a) {
//		System.out.println("one-arg float add method called");
//	}

}
