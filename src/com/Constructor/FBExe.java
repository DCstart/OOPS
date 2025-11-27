package com.Constructor;

public class FBExe {
 public static void main(String [] args) {
	 Facebook fb= new Facebook("dc",234567890L,1234,22);
	 fb.selfintro();
	 System.out.println("-------------");
	 fb.updateun("ut", 1234);
	 fb.selfintro();
 }
}
