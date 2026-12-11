package com.collectionsframework;

import java.util.Collection;
import java.util.LinkedList;

public class TestCollectionsDemo3 {

	public static void main(String[] args) {
		
		Collection<Integer> c1 = new LinkedList<>();
		c1.add(10);
		c1.add(20);
		
		Collection<Integer> c2 = new LinkedList<>();
		
		System.out.println(c1.equals(c2));
		c2.add(20);
		c2.add(10);
	}
	
}
