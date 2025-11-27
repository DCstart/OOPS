package com.methodoverloading;

public class FBExe {

	public static void main(String[] args) {
		FBLogin fb=new FBLogin("dc",1234567L,98);
		fb.login("dc",98);
		fb.login(123456L, 98);
	}
}
