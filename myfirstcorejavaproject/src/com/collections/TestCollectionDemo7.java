package com.collections;

import java.util.ArrayList;
import java.util.Collection;

// Convert Collections into an array
public class TestCollectionDemo7 {

	public static void main(String[] args) {
		
		Collection<String> indiaTeam = new ArrayList<>();
		indiaTeam.add("Rohit");
		indiaTeam.add("Gill");
		indiaTeam.add("Virat");
		indiaTeam.add("Ruturaj");
		indiaTeam.add("KL Rahul");
		indiaTeam.add("Hardhik");
		indiaTeam.add("Jadeja");
		indiaTeam.add("Anshual");
		indiaTeam.add("Kuldeep");
		indiaTeam.add("Siraj");
		indiaTeam.add("Bumrah");
		
		System.out.println("Team India: " + indiaTeam);
		
		Object[] objs = indiaTeam.toArray();
		for(Object o : objs) {
			System.out.println(o);
		}
		
		System.out.println("-----------------------------");
		
		String[] objs2 = indiaTeam.toArray(new String[indiaTeam.size()]);
		for(String name: objs2) {
			System.out.println(name);
		}

	}

}
