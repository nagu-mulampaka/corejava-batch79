package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo10 {

	public static void main(String[] args) {
		
		// Constructs an empty list with an initial capacity of ten.
		List<Integer> jersyNumber = new ArrayList<>();
		
		// 0 1 2
		System.out.println(jersyNumber.size()); // 0
		jersyNumber.add(18);
		jersyNumber.add(45);
		jersyNumber.add(33);
		jersyNumber.add(8);
		jersyNumber.add(10);
		jersyNumber.add(31);
		jersyNumber.add(11);
		jersyNumber.add(3, 7); 
		
		// Exception in thread "main" 
		// java.lang.IndexOutOfBoundsException: Index: 20, Size: 8
		// jersyNumber.add(20, 66);
		
		// jersyNumber.remove(18);
		
		System.out.println(jersyNumber);
	}

}
