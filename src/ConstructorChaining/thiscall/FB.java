package ConstructorChaining.thiscall;

public class FB {

	String un;
	int pass;
	long mob;
	int age;
	String email;
	
	public FB(String un,int pass,long mob,int age) {
		this.un=un;
		this.pass=pass;
		this.mob=mob;
		this.age=age;
	}
	public FB(String un,int pass,long mob,int age,String email) {
		this(un,pass,mob,age);
		this.email=email;
	}
	public void details() {
		System.out.println(un);
		System.out.println(pass);
		System.out.println(mob);
		System.out.println(age);
		if(email !=null)
		System.out.println(email);
	}
}
