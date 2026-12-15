package com.collections;

class Student {

}

public class TestCollectionDemo8 {

	public static void main(String[] args) {

		Student student = new Student();

		Object[] obj = new Object[10];
		obj[0] = "Nagu";
		obj[1] = 100;
		obj[2] = 200.5;
		obj[3] = 200.4F;
		obj[4] = 200L;

		for (Object each : obj) {
			System.out.println(each);
		}

	}

}
