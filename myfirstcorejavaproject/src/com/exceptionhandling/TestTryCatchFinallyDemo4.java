package com.exceptionhandling;

public class TestTryCatchFinallyDemo4 {

	void main(String[] args) {
		System.out.println(add());

	}

	int add() {
		int a = 100;
		try {
			System.out.println(10 / 0);
		} catch (Exception e) {
			return a * 3;
		} finally {
			return a * 4;
		}
	}

}
