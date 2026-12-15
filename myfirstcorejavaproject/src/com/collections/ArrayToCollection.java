package com.collections;

import java.util.Arrays;
import java.util.List;

public class ArrayToCollection {

	public static void main(String[] args) {

		String[] names = { "Nagu", "Hemanth", "Shiva", "Yesu" };
		
		for (String name : names) {
			System.out.println(name);
		}
		System.out.println("---------------------------------");
		
		// Converting Array to List
		List<String> list = Arrays.asList(names);
		System.out.println(list);
	}

}
