package com.constructor_overloading;

public class fbexe {
	public static void main(String[] args) {
		Facebook fb1 =new Facebook("dc",1234);
		fb1.selfintro();
		Facebook fb2=new Facebook(12345,1234567890l);
		fb2.selfintro();
		Facebook fb=new Facebook("dc",1234,23456789L);
		fb.selfintro();
	}
}
