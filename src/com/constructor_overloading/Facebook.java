package com.constructor_overloading;

public class Facebook {

	String un;
	int password;
	long mob;
	public Facebook(String un, int password) {
		super();
		this.un = un;
		this.password = password;
	}
	public Facebook(int password, long mob) {
		super();
		this.password = password;
		this.mob = mob;
	}
	
	public void selfintro() {
		if(un !=null) {
		System.out.println(un);
		}
		System.out.println(password);
		if(mob!=0) {
		System.out.println(mob);
	}
	}
	public Facebook(String un, int password, long mob) {
		super();
		this.un = un;
		this.password = password;
		this.mob = mob;
	}
	
}
