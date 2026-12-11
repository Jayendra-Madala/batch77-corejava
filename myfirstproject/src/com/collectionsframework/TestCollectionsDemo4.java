package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class TestCollectionsDemo4 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		Collection<Integer> c = new ArrayList<>();
		
		c.add(10);
		c.add(20);
		c.add(0);
		c.add(40);
		c.add(70);
		
		System.out.println(c);
		
Collection<Integer> c1 = new ArrayList<>();
		
		c1.add(70);
		c1.add(2);
		c.add(90);
		c.add(80);
		c.add(780);
		c1.addAll(c);
		
		System.out.println(c1);
		
	}

}
