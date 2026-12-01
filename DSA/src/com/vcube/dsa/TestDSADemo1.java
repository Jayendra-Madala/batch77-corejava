package com.vcube.dsa;

import java.util.Scanner;

public class TestDSADemo1 {
	static int search(int[] arr,int key){
		for(int i = 0 ; i < arr.length ; i++) {
			if(arr[i] == key) {
				return i;
			}
		}
		return -1;
	}
	public static void main(String[] args) {
		System.out.println("Main method started");
		
		int[] arr = {19,21,69,43,12};
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a key");
		int key = sc.nextInt();
		System.out.println("Key index is : " + search(arr,key));
		System.out.println("Main method ended");
	}

}
