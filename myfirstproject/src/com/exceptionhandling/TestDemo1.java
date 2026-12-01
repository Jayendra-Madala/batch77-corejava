package com.exceptionhandling;

import java.util.Scanner;

public class TestDemo1 {

	public static void main(String[] args) throws JaysException {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter age : ");
		int age = sc.nextInt();
		
		if(age > 18) {
			System.out.println("Congracts you are eligiblie for driving ");
		}
		else {
			throw new JaysException("Babu neeku appude driving avasarama!!!");
		}
	}

}
