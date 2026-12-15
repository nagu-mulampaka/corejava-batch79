package com.collections;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionDemo9 {

	public static void main(String[] args) {
		System.out.println("main method started");
		
		List<String> names = new ArrayList<String>();
		
		names.add("Ayush Mhatre");
		names.add("Ruturaj Gaikwad");
		names.add("Sanju Samson");
		names.add("Dewald Brevis");
		names.add("Kartik Sharma");
		names.add("Shivam Dube");
		names.add("Liam Livingstone");
		names.add("Jamie Overton");
		names.add("Noor Ahmad");
		names.add("Anshul Kamboj");
		names.add("Mukesh Choudhary");
		names.add("Matheesha Pathirana");
		
		names.add(4, "Urvil Patel");
		names.add(12, "Deepak Chahar");
		System.out.println(names);
	}

}
