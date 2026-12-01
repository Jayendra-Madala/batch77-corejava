package com.fileio;

import java.io.File;
import java.io.IOException;

public class TestFileDemo1 {
	public static void main(String args[]) throws IOException {
		System.out.println("Main method started");
		
		File f = new File("D:\\hello.excel");
		f.createNewFile();
		
		System.out.println("Main method ended");
	}
}
