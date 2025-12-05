package com.collection;

import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

public class ListIteratorDemo {

	public static void main(String[] args) {
		List l=new ArrayList();
		l.add(10);
		l.add("pratiksha");
		l.add("patil");
		l.add("20");
		
		ListIterator itr=l.listIterator();
		while(itr.hasNext())
		{
			System.out.println(itr.next());
		}
	
	}
}
