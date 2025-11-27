package ConstructorChaining;

public class Employee extends Human {

	double sal;
	public Employee(String name,int id,long mob,double sal) {
		super(name,id,mob);
		this.sal=sal;
		
		
	}
	
	public void details() {
		System.out.println(name);
		System.out.println(id);
		System.out.println(mob);
		System.out.println(sal);
	}
}
