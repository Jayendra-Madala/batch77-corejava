package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestCollectionsDemo6 {

	public static void main(String[] args) {
		
		List<Integer> numbers = new ArrayList<>();
		System.out.println(numbers.size());
		numbers.add(10);
		numbers.add(20);
		numbers.add(0,30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(2,60);
		System.out.println(numbers);
	}

}


	