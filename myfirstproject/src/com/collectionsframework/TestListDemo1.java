package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestListDemo1 {

	public static void main(String[] args) {
		
		List<Integer> numbers = new ArrayList<>();
		
		numbers.add(1);
		numbers.add(2);
		numbers.add(3);
		numbers.add(4);
		numbers.add(6);
		numbers.add(5);
		numbers.add(4,5);
		numbers.set(4, 5);
		
		numbers.remove(numbers.indexOf(7));
		System.out.println(numbers);
		
	}

}
