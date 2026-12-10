package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionsDemo2 {

	public static void main(String[] args) {
		
		Collection<String> boys = new ArrayList<>();
		boys.add("Harish");
		boys.add("sai");
		boys.add("Jay");
		
		Collection<String> girls = new ArrayList<>();
		girls.add("pooja");
		girls.add("Pooji");
		girls.add("bhagavathi");
		
		System.out.println(boys);
		System.out.println(girls);
		System.out.println("------------------------------------------------");
		
		Collection<String> students = new ArrayList<>();
		students.addAll(girls);
		students.addAll(boys);
		
		
		System.out.println(students);
	}

}
