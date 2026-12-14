package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo1 {

	public static void main(String[] args) {
		
		// Collection is a raw type. 
		// References to generic type Collection<E> should be parameterized
		Collection<String> c1 = new ArrayList<>();
		
		c1.add("Mulampaka Nagu");
		c1.add("Java Full Stack");
		c1.add("Vcube Software Solutions");
		c1.add(null);
		System.out.println(c1);
	}
}
