package com.collection;

import java.util.Vector;

public class VectorDemo {
   public static void main(String[] args) {
	Vector v=new Vector();
	v.add(10);
	v.add("abc");
	v.add(10.5);
	v.add(null);
	v.add(null);
	
	System.out.println(v);
	System.out.println(v.capacity());
	
	
}
}
