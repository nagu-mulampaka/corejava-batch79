package com.collections;

import java.util.ArrayList;
import java.util.Collection;

// add, addAll, clean, contains, containsAll
// remove, removeAll,
public class TestCollectionDemo2 {

	public static void main(String[] args) {

		Collection<String> boys = new ArrayList<>();
		boys.add("Nagu");
		boys.add("Hemanth");
		boys.add("Shiva");
		boys.add("Hari");
		boys.add("Yesu");
		boys.add("Mahesh");
		System.out.println(boys);

		Collection<String> girls = new ArrayList<>();
		girls.add("Parthibha");
		girls.add("Roshini");
		girls.add("Lavanya");
		girls.add("Meghena");
		girls.add("Priya");
		System.out.println(girls);

		Collection<String> students = new ArrayList<>();
		// Adds all of the elements in the specified collection to this collection.
		students.addAll(boys);
		students.addAll(girls);
		
		// Removes all of the elements from this collection
		boys.clear();
		System.out.println(boys);
		System.out.println(students);
		
		// Returns true if this collection contains the specified element.
		System.out.println(students.contains("Nagu"));
		
		Collection<String> kids = new ArrayList<>();
		kids.add("Nikhil");
		
		// Returns true if this collection contains all of the elements 
		// in the specified collection.
		System.out.println(students.containsAll(boys));
		System.out.println(students.containsAll(kids)); // true

	}

}
