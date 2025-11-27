package TypeCasting.widening;

public class Demo1 {

	public static void main(String[] args) {
		
		System.out.println(getEmployee("id"));
	}
	
	public static double getEmployee(String s) {
		if(s=="id") {
			return 123;
		}
		else if(s=="mob") {
			return 982012391001L;
		}
		else if(s=="sal") {
			return 20000.12;
		}
		return 0;
	}
}
