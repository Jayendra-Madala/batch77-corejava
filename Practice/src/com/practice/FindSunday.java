package com.practice;
import java.util.Scanner;
public class FindSunday {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter no. of days : ");
		int n = sc.nextInt();
		System.out.println("Enter the day : ");
		String day = sc.next();
		
		String[] days = {"mon","tues","wed","thurs","fri","sat","sun"};
		
		int index = 0;
		
		for(int i = 0 ; i < days.length ; i++) {
			if(days[i].equals(day)) {
				index = i;
			}
		}
			int count = 0;
			for(int i1 = 1 ; i1 <= n ; i1++) {
				if((index + i1) % 7 == 6) {
					count++;		
					
				}
			}
		System.out.println(count);
		sc.close();
	}

}
