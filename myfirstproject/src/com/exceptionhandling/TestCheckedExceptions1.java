package com.exceptionhandling;

import java.io.File;

public class TestCheckedExceptions1 {

	public static void main(String[] args) {
		System.out.println("Main method started !!");
		
		File f  = new File("C:\\Users\\jayen\\.vega\\workspaces\\Jay.txt");
		try {
		boolean status = f.createNewFile();
		if(status) {
			System.out.println("File created successfully");
		}
		else {
			System.out.println("Something went wrong");
		}
		}
		catch(Exception e){
			e.printStackTrace();
		}
	}

}
