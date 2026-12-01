package com.fileio;

import java.io.File;

public class TestFileDemo2 {

	public static void main(String[] args) {
		File f = new File("D:\\");
		int count = 0;
		String[] names = f.list();
		
		for(String name : names) {
			System.out.println(name);
			count++;
		} 
		
		System.out.println("The total files from a folder : " + count);
	}

}
