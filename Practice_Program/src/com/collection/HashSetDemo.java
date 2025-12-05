package com.collection;

import java.util.HashSet;

public class HashSetDemo {
  public static void main(String[] args) {
	HashSet hs=new HashSet();
	hs.add(10);
	hs.add("abc");
	hs.add(10.5);
	hs.add("c");
	System.out.println(hs);
}
}
