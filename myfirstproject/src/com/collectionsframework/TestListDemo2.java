package com.collectionsframework;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

public class TestListDemo2 {

	public static void main(String[] args) {
		
		List<String> names = new LinkedList<>();
		
		names.add("Jayendra");
		names.add("King");
		names.add("Hero");
		names.add("I ' M possible");
		names.add("Success");
		names.add("Winner");
		names.add(1,"Srikanth");
		
		System.out.println(names);
		names.remove(2);
		System.out.println(names);
		System.out.println("--------------------------------------");
		
		ListIterator<String> li = names.listIterator();
		
		while(li.hasPrevious()) {
			System.out.println(li.previous());
		}
	}

}
