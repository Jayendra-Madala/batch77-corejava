package com.fileio;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;

public class TestFileDemo3 {

	public static void main(String[] args) throws IOException {
		File f1 = new File("D:\\jay.txt");
		FileReader fr = new FileReader(f1);
		
		int i = fr.read();
		while(i != -1) {
			System.out.println(i);
		}
	}

}
