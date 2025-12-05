package com.collection;

import java.util.ArrayList;

public class CollectionDemo {
 public static void main(String[] args) {
	ArrayList al=new ArrayList<>();
	al.add("pratiksha");
	al.add(10);
	al.add("C");
	
	System.out.println(al);
	
	ArrayList al2=new ArrayList();
	al2.add("aaa");
	al2.add("bbb");
	al2.add("ccc");
	
	System.out.println(al2);
	al.addAll(al2);
	System.out.println(al);
	
	System.out.println(al.contains(100));
	System.out.println(al.contains("C"));
			
 }
}
