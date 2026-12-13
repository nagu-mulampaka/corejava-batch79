package com.exceptionhandling;

public class NaguException extends RuntimeException {
	
	NaguException() {
		
	}
	
	NaguException(String s) {
		super(s);
	}
}
