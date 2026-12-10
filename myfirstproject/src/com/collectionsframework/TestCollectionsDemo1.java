package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;


public class TestCollectionsDemo1 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		Collection c = new ArrayList<>();
		c.add("Jay");
		c.add("Java");
		c.add(50500);
		System.out.println(c);
	}

}
