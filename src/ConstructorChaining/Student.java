package ConstructorChaining;

public class Student extends Human {

	double fees;
	public Student(String name,int id,long mob,double fees) {
		super(name,id,mob);
		this.fees=fees;
	}
	
	public void StudentDetails() {
		System.out.println(name);
		System.out.println(id);
		System.out.println(mob);
		System.out.println(fees);
	}
}
