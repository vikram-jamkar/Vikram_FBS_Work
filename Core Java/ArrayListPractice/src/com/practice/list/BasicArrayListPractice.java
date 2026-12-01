package com.practice.list;

import java.util.ArrayList;
import java.util.Comparator;

public class BasicArrayListPractice {

	    public static void main(String[] args) {
		ArrayList<String> list1 = new ArrayList<>();
		list1.add("mobile");
		list1.add("tv");
		list1.add("laptop");//ye data array list me add karta he
		list1.set(1, "ok");//ye data set karta he
		list1.remove(1);//ye data me se remove karta he
		for(int i=0;i<list1.size();i++) {
		System.out.println("get()"+list1.get(i));//ye  index i ka data element nikal kar deta h
		}		
		        System.out.println("contains():"+list1.contains("mobile"));//Yeh check karta hai ki "mobile" list ke andar hai ya nahi (true ya false).
		        System.out.println("indexOf():"+list1.indexOf("laptop"));
		        System.out.println("isEmpty:()"+list1.isEmpty());//list mt he ya nahi ager mthe true nahi mt nahi he false
                list1.sort(Comparator.reverseOrder());
                System.out.println("reverse"+list1);
	    }}
