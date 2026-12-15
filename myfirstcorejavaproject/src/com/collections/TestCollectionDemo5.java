package com.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionDemo5 {

	public static void main(String[] args) {
		System.out.println("main method started");

		Collection<String> names = new ArrayList<>();
		names.add("Nagu");
		names.add("Ruturaj");
		names.add("Dhoni");
		names.add("Dube");
		names.add("Jadeja");
		names.add("Samson");
		names.add("Matre");

		System.out.println(names);
		System.out.println("--------------------------");

		// for each loop can help to represent the values
		// one after another like below
		System.out.println("====== Representing values using for each loop ======");
		for (String name : names) {
			System.out.println(name);
		}
		System.out.println("--------------------------");
		
		// Collection interface we cannot go on work with the for loop
		// for(int i = 0; i<names.size(); i++) {
		//	System.out.println(names[i]);
		// }

		// Returns an iterator over the elements in this collection.
		// Iterator is the Universal Cursor 
		System.out.println("====== Representing values using for Iterator ======");
		Iterator<String> itr = names.iterator();
		while (itr.hasNext()) {
			// System.out.println(itr.next());
			String nm = itr.next();
			if (nm.equals("Jadeja")) {
				itr.remove();
			}
		}
		System.out.println(names);
	}
}
