package com.Constructor;

public class emp {
     
	int id;
	String name;
	double sal;
	
	public emp(int id,String name,double sal) {
		this.id=id;
		this.name=name;
		this.sal=sal;
	}
	public void selfintro() {
		System.out.println(id);
		System.out.println(name);
		System.out.println(sal);
	}
}
