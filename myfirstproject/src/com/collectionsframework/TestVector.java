package com.collectionsframework;

import java.util.List;
import java.util.Vector;

public class TestVector {

	public static void main(String[] args) {
		Vector<Integer> l = new Vector<>();
		
		l.addElement(10);
		l.addElement(10);
		l.addElement(10);
		l.addElement(10);
		l.addElement(10);
		l.addElement(10);
		
		for(Integer i : l) {
			System.out.println(i);
		}
		
		System.out.println(l);
	}

}
