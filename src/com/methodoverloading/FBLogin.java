package com.methodoverloading;

public class FBLogin {

	String un;
	long mob;
	int pass;
	
	
	public FBLogin(String un, long mob, int pass) {
		super();
		this.un = un;
		this.mob = mob;
		this.pass = pass;
	}

	public void login(String un,int pass) {
		if(this.un==un && this.pass==pass) {
			System.out.println("login succesfully");
		}
	}
	
	public void login(long mob,int pass) {
		if(this.mob==mob && this.pass==pass) {
			System.out.println("logind succesfully");
		}
	}
	
}
