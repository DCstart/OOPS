package superr;

public class Savings extends BankAccount{
	
 String email;
	public Savings(String un,double bal,long accno,String bn,String email) {
		
		super(un,bal,accno,bn);
		this.email=email;
	}
	
	@Override
	public void deposit(int amt) {
		if(amt>0) {
			bal+=amt;
			System.out.println("remaining bal"+bal);
		}else {
			System.out.println("enter valid amt");
		}
		
	}
	
	
	public void withdraw(int amt) {
		if(bal-amt>0) {
			bal-=amt;	System.out.println("remaining bal"+bal);
		}else {
			System.out.println("enter valid amt");
		}
	}
	
	public void details() {
		super.details();
		System.out.println(email);
	}
}
