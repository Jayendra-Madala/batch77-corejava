package com.vcube.dsa;

public class TestDSADemo2 {
	public static void main(String args[]) {
		System.out.println("Main method started");
		int arr[] = {11,23,44,56,67,78,98};
		
		int key = 44;
		
		
		System.out.println("Element found at : " + binarysearch(arr,key));
		
		System.out.println("Main method ended");

	}
	
	static int binarysearch(int arr[],int key) {
		
		int low = 0; //Lowest possible index
		int high = arr.length - 1 ; //Highest possible index
		
		while(low <= high) {
			int mid = (low + high) / 2;
			
			if(arr[mid] == key) {
				return mid; //Best case-> omega(1)
			}
			
			else if(key < arr[mid]) {
				high = mid - 1;
			}
			
			else {
				low = mid + 1;
			}
		}
		
		
		
		
		
		return -1;
	}
}
