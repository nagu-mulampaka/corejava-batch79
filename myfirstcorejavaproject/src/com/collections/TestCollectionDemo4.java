package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo4 {

	public static void main(String[] args) {
		
		Collection<String> names = new ArrayList<>();
		names.add("Suresh");
		
		if(names.isEmpty()) {
			names.add("Nagu");
			names.add("Hemanth");
			names.add("Shiva");
		}
		System.out.println(names);
		System.out.println("-------------------------");
		
		Collection<String> c1 = new ArrayList<>(); // []
		c1.add("A");
		c1.add("B"); // 91 * 31 + 66 = 3042
		System.out.println(c1.hashCode());
		
		// step 1 : Calculate "AB" .hashCode()
		// Java String hashCode formula : hash = 31 x hash + character
		// initially hash value is 0
		// for A (ASCII value 65) --> hashCode : 31 * 0 + 65 = 65
		// for B (ASCII value 66) --> hashCode : 31 * 65 + 66 = 2081
		
		// step 2 : calculate ArrayList hashCode()
		// ArrayList formula : hashCode = 31 X perviousHashCode + elementHashCode
		// initially : hashCode = 1
		// only one element : "AB"
		// hashCode = 31 * 1 + 2081 = 31 + 2081 = 2112
		
		// [] --> hash is 1 --> 1 * 31 + 65 --> cal * 31 + 66
		Collection<String> c2 = new ArrayList<>(); 
		c2.add("AB"); // 2112
		System.out.println(c2.hashCode());
		
		// 2081 --> hash is 0 --> 0 * 31 + 65 = cal * 31 + 66
		System.out.println("AB".hashCode());

	}

}
