package com.constructor_overloading;

public class GoogleForm {

	String fn;
	String mn;
	String ln;
	long mob;
	int age;
	long altmob;
	String country;
	public GoogleForm(String fn, String mn, String ln, long mob, int age, long altmob, String country) {
		super();
		this.fn = fn;
		this.mn = mn;
		this.ln = ln;
		this.mob = mob;
		this.age = age;
		this.altmob = altmob;
		this.country = country;
	}
	public GoogleForm(String fn, String mn, String ln, long mob, int age, String country) {
		super();
		this.fn = fn;
		this.mn = mn;
		this.ln = ln;
		this.mob = mob;
		this.age = age;
		this.country = country;
	}
	public GoogleForm(String fn, String ln, long mob, int age, long altmob, String country) {
		super();
		this.fn = fn;
		this.ln = ln;
		this.mob = mob;
		this.age = age;
		this.altmob = altmob;
		this.country = country;
	}
	public GoogleForm(String fn, String ln, long mob, int age, String country) {
		super();
		this.fn = fn;
		this.ln = ln;
		this.mob = mob;
		this.age = age;
		this.country = country;
	}
	public void selfIntro() {
		System.out.println(fn);
		if(mn!=null) {
		System.out.println(mn);
		}
		System.out.println(ln);
		System.out.println(mob);
		System.out.println(age);
		if(altmob!=0) {
		System.out.println(altmob);
		}
		System.out.println(country);
	}
	
	
}
