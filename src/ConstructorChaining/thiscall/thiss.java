package ConstructorChaining.thiscall;

public class thiss {

	public thiss() {
		this(10);
		System.out.println("sql");
	}
	public thiss(int a) {
		this(98.5);
		System.out.println("java");
	}
	
	public thiss(double d) {
		System.out.println("css");
	}
	
	
}
