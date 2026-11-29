package com.exceptionhandling;

public class TestNestedtryCatchDemo {

	public static void main(String[] args) {
		System.out.println("Main method started");
		try {
			System.out.println("in try -1");
			System.out.println(10/0);
			try {
				System.out.println("in try -2");
			}
			catch(Exception e) {
				System.out.println("in catch -2");
			}
		}
		
		catch(Exception e) {
			System.out.println("in catch -1");
			try {
				System.out.println("in try -3");
			}
			catch(Exception e1) {
				System.out.println("in catch -3");
			}
		}
		
		System.out.println("Main method ended");
	}

}
