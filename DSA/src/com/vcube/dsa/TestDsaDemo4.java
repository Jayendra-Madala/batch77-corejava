package com.vcube.dsa;

import java.util.Scanner;

public class TestDsaDemo4 {

	public static void main(String[] args) {
		
		int[][] arr= new int[2][3];
		arr[0][1] = 2;
		arr[1][2] = 3;
		for(int i = 0; i < arr.length ; i++) {
			for(int j = 0 ; j < arr[i].length ; j++) {
				System.out.print(arr[i][j] + " ");
			}
			System.out.println();
		}
	}

}
