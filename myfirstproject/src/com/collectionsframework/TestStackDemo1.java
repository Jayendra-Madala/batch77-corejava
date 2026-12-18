package com.collectionsframework;

import java.util.Stack;

public class TestStackDemo1 {

	public static void main(String[] args) {
		Stack<String>  books = new Stack<>();
		
		books.push("J2SE");
		books.push("J23E");
		books.push("J23E6");
		books.push("J2S12E");
		books.push("J2SE4");
		
		books.pop();
		books.peek();
		System.out.println(books);
		
		
	}

}
