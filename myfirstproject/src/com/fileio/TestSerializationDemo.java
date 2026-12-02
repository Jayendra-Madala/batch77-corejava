package com.fileio;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Employee implements Serializable{
	String username = "Ram";
	String password = "jay123";
}

public class TestSerializationDemo {

	public static void main(String[] args) throws IOException {
		
		Employee emp1 = new Employee();
		
		File f  = new File("D:\\123.serializable");
		FileOutputStream fos = new FileOutputStream(f);
		try(ObjectOutputStream oos = new ObjectOutputStream(fos)){
		oos.writeObject(emp1);
		}
	}

}
