package superr;

public class BankAccount {

	String un;
	double bal;
	long accno;
	String bn;
	public BankAccount(String un,double bal,long accno,String bn) {
		this.un=un;
		this.bal=bal;
		this.accno=accno;
		this.bn=bn;
	}
	public void deposit(int amt) {
		System.out.println("it will inherit");
	}
	public void withdraw(int amt) {
		System.out.println("it will inherit");
	}
	public void checkbal() {
		System.out.println(bal);
	}
	public void details() {
		System.out.println(un);
		System.out.println(accno);
		System.out.println(bn);
	}
	
}
