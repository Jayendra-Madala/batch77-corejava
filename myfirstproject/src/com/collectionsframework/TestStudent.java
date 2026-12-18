package com.collectionsframework;

import java.util.ArrayList;
import java.util.List;

public class TestStudent {
	public static void main(String args[]) {
		
		Student s1 = new Student(1,"Rahul",21);
		Student s2= new Student(3,"Rohit",22);
		Student s3 = new Student(4,"Rapa",23);
		Student s4 = new Student(5,"Rajat",24);
		Student s5 = new Student(6,"Ramesh",25);
		
		System.out.println(s1);
		List<Student> studentList = new ArrayList<>();
		studentList.add(s1);
		studentList.add(s2);
		studentList.add(s4);
		studentList.add(s3);
		studentList.add(s5);
		
		System.out.println(studentList);
		
		
	}
}
