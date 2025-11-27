package TypeCasting.widening;

public class Demo {

	public static void add(double a,double b) {
	
		System.out.println(a+b);
	}
	
	public static void main(String[] args) {
		add(1,3);
		add(1234.5,892);
		add('a','b');
		
		
	}
}
