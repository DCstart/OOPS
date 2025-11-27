package com.constructor_overloading;

public class gfExe {
public static void main(String[] args) {
	GoogleForm gf=new GoogleForm("n","d","c",12345567L,18,56543L,"India");
	gf.selfIntro();
	System.out.println("-----------");
	GoogleForm gf1=new GoogleForm("ut","s",123456L,19,"India");
	gf1.selfIntro();
}
}
