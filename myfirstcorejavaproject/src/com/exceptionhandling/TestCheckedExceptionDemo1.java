package com.exceptionhandling;

import java.io.File;
import java.io.IOException;

// for every checked exceptions there are two scenarios
// IOException
// scenario 1 : whenever compiler checks --> createNewFile()
// scenario 2 : when you will get runtime Exception --> 
// java.io.IOException : The system cannot find the path specified
// Note : Throws keyword is not for Unchecked Exception 
//        Throws keyword is for Checked Exception
public class TestCheckedExceptionDemo1 {

	public static void main(String[] args) throws IOException {
		System.out.println("main method started");
		
		File f = new File("D:\\File\\hello.pdf");
//		try {
//			f.createNewFile(); // Unhandled exception type IOException
//		} catch(IOException e) {
//			System.out.println(e.getMessage());
//			e.printStackTrace();
//		}
		
		// throws is the keyword to satisfy the compiler when we have checked Exception.
		// Q) what is the difference try-catch vs throws ..?
		// whenever we are looking for graceful termination then go for try catch blocks
		// if we are looking for just satisfy compiler then go for throws.
		
		// Q) can we use throws for Un-checkedException ..?
		// Yes but there is no impact
		
		// Note : if any method throws Exception, the called method must throw the same Exception
		// is the concept called Exception Propagation.
		
		// try-catch --> for graceful termination 
		// throws --> for satisfy the compiler (abnormal termination)
		f.createNewFile();
		
		System.out.println("main method ended");
		System.out.println("main method ended");
		System.out.println("main method ended");
	}

}
