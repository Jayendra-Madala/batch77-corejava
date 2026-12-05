package com.practice;

public class PrimeNumbers {

	public static void main(String[] args) {
		int  n = 2; 
		int count = 0;
		
		while(count < 100) {
			int factors = 0 ;
			for(int i = 1 ; i <= n ; i++ ) {
				if(n % i == 0){
					factors++;
				}
			}
			if(factors == 2) {
				System.out.println(n + " ");
				count++;
			}
			
			n++;
			
		}
	}

}
