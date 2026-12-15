package com.collections;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionDemo6 {

	public static void main(String[] args) {
		
		Collection<String> csk = new ArrayList<>();
		csk.add("Ruturaj");
		csk.add("Dhoni");
		csk.add("Dube");
		csk.add("Jadeja");
		csk.add("Samson");
		csk.add("Matre");
		System.out.println("CSK Team: " + csk);
		
		Collection<String> mi = new ArrayList<>();
		mi.add("Rohit");
		mi.add("Surya");
		mi.add("Tilak");
		mi.add("Bumrah");
		mi.add("Hardik");
		mi.add("Naman");
		System.out.println("MI Team: " + mi);
		
		Collection<String> allNames = new ArrayList<>();
		allNames.addAll(csk);
		allNames.addAll(mi);
		
		System.out.println("All Team Names: " + allNames);
		
		csk.remove("Jadeja");
		System.out.println("After Remove Jadeja: " + csk);
		// names.removeAll(names);
		
		// allNames.clear();
		allNames.removeAll(mi);
		System.out.println("After Remove MI team: " + allNames);
		
		// length vs length() vs size()
		// length is for array
		// length() is for String
		// size() is for Collection
		System.out.println("Size of the allNames: " + allNames.size());

	}

}
