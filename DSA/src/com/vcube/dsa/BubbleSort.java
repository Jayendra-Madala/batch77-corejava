package com.vcube.dsa;

import java.util.Arrays;

public class BubbleSort {

	public static void main(String[] args) {
		int temp = 0;
		int[] arr = {7,8,3,2,4,5};
		for(int i = 0 ; i < arr.length ; i++) {
			for(int j = 0 ; j < arr.length  - 1;j++) {
				if(arr[j] > arr[j + 1]) {
					temp = arr[j];
					arr[j] = arr[j + 1];
					arr[j + 1] = temp;
				}
			}
		}
		System.out.println(Arrays.toString(arr));
	}

}
