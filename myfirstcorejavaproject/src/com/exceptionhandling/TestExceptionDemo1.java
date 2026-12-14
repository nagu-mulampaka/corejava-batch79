package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

// Exception Propagation Example
public class TestExceptionDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		hello();
		System.out.println("main method ended");
	}
	
	public static void hello() throws IOException {
		File f = new File("D:\\File\\hello.txt");
		f.createNewFile();
	}

}