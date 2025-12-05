package com.collection;

import java.util.Enumeration;
import java.util.Vector;

public class EnumarationDemo {
   public static void main(String[] args) {
	Vector v=new Vector();
	   v.add(10);
	   v.add("abc");
	   v.add(10.5);
	   
	   Enumeration e=v.elements();
	   while(e.hasMoreElements())
	   {
		   System.out.println(e.nextElement());
	   }
}
}
