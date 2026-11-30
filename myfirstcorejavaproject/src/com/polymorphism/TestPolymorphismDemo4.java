package com.polymorphism;

// string converted object
// null converted object
public class TestPolymorphismDemo4 {

	void main(String[] args) {
		System.out.println("main method started !!");
		
		// info("nagu");
		// info(null); // The method info(Integer) is ambiguous for the type TestPolymorphismDemo4
		welcome("Nagu");
		
		System.out.println("main method ended");
	}
	
// Duplicate method welcome(String) in type TestPolymorphismDemo4
//	String welcome(String s) {
//		return s;
//	}
	
	void welcome(String s1) {
		System.out.println(s1);
	}
	
	void info(Integer i) {
		System.out.println("Integer method called");
	}
	
	void info(String s) {
		System.out.println("String method called");
	}
	
	void info(Object o) {
		System.out.println("Object method called");
	}

}
