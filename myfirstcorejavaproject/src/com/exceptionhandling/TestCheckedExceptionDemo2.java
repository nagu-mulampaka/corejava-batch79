package com.exceptionhandling;

import java.io.FileReader;
import java.io.IOException;

// FileNotFoundException
// Read the content from the file to console !!
// Scenario 1 : When we create an object of FileReader
// Scenario 2 : When the file is not available ..!
// Exception in thread "main" 
// java.io.FileNotFoundException: D:\File\hell.txt (The system cannot find the file specified)
public class TestCheckedExceptionDemo2 {

	public static void main(String[] args) throws IOException, InterruptedException {
		System.out.println("main method started");

		// Unhandled exception type FileNotFoundException
		FileReader fr = new FileReader("D:\\File\\hello.txt");

		// Unhandled exception type IOException
		int i = fr.read();

		while (i != -1) {
			System.out.print((char) i);
			i = fr.read();
			Thread.sleep(500);
		}
		System.out.println("\nmain method ended");
	}

}
