package com.collection;

import java.util.Stack;

public class StackDemo {
    public static void main(String[] args) {
		Stack s=new Stack();
		
		s.add(10);
		s.add("abc");
		s.add(20);
		s.add(10.5);
		s.add(30);
		s.add(30);
		s.add(null);
		s.add(null);
		System.out.println(s);
		s.pop();
		System.out.println(s);
		System.out.println(s.peek());
		
	}
}
