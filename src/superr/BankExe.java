package superr;

public class BankExe {

	public static void main(String[] args) {
		Savings s1=new Savings("dc",500,345678L,"sbi","nds@gamil");
		s1.details();
		s1.deposit(10);
		s1.checkbal();
		s1.withdraw(600);
		s1.checkbal();
		
		System.out.println("---------");
		current c1=new current("du",700,23456L,"sbi",4567890L);
		c1.deposit(100);
		c1.withdraw(300);
		
		
	}
}
