package com.collectionsframework;

import java.util.Stack;

public class TestStackDemo2 {

	public static void main(String[] args) {
		
		Stack<Integer> rollNum = new Stack<>();
		
		if(rollNum.isEmpty()) {
			rollNum.push(19);
			rollNum.push(21);
			rollNum.push(23);
		}
		
		System.out.println(rollNum);
		
		System.out.println(rollNum.search(19));
		
	}

}
