package com.java.linkedlist;

import java.util.LinkedList;

public class LinkedListDemo {

	public static void main(String[] args) {
		LinkedList<Integer> list1 = new LinkedList<>();
		
		list1.add(10);
		list1.add(20);
		list1.add(30);
		list1.set(2, 30);
		list1.remove(1);
		list1.addLast(3);
		list1.addFirst(12);
		for(int i =0;i<list1.size();i++) {
			System.out.println(list1.getFirst());
		}
		
      System.out.println(list1);

	}

}
