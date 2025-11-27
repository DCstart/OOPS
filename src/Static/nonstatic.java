package Static;

public class nonstatic {

	{
		System.out.println("non-static");
	}
	public nonstatic() {
		System.out.println("in-constructor");
	}
	public static void main(String[] args) {
		
		
		System.out.println("in-main");
		new nonstatic();
	}
	{
		System.out.println("non-static 2");
	}
}
