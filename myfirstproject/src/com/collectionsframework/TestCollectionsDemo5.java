package com.collectionsframework;

import java.util.ArrayList;
import java.util.Collection;

public class TestCollectionsDemo5 {

	public static void main(String[] args) {
		System.out.println("Main method started");
		
		Collection<String> fruits = new ArrayList<>();
		fruits.add("Mango");
		fruits.add("Banana");
		fruits.add("tomato");
		fruits.add("papaya");
		System.out.println(fruits);
		
		Collection<String> vegetables= new ArrayList<>();
		vegetables.add("keera");
		vegetables.add("potato");
		vegetables.add("brinjal");
		vegetables.add("karbuja");
		vegetables.add("kakarakay");
		System.out.println(vegetables);
		
		System.out.println(fruits.retainAll(vegetables));
		
		
		System.out.println("Main method ended");
	}

}
