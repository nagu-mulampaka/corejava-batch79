package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo3 {

	public static void main(String[] args) {
		
		// compares the specified object with this collection for equality.
		Collection<Integer> c1 = new ArrayList<>(); // []
		c1.add(20); // 1 * 31 + 20 = 51
		c1.add(10); // 51 * 31 + 10 = 1591
		System.out.println(c1.hashCode()); // 1591
		
		Collection<Integer> c2 = new ArrayList<>(); // []
		c2.add(10); // 1 * 31 + 10 = 41
		c2.add(20); // 41 * 31 + 20 = 1291
		System.out.println(c2.hashCode()); // 1291
		
		System.out.println(c1.equals(c2));

	}

}
