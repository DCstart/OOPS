package com.Constructor;

public class Facebook {

	String username;
	long mob;
	int password;
	int age;
	
	public Facebook(String username,long mob,int password,int age) {
		this.username=username;
		this.mob=mob;
		this.password=password;
		this.age=age;
		
	}
	
	public void selfintro() {
		System.out.println(username);
		System.out.println(mob);
		System.out.println(password);
		System.out.println(age);
	}
	
	public void updateun(String username,int password) {
		if(this.password==password) {
			this.username=username;
		}
	}
	
}
