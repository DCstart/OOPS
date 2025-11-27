package superr;

public class current extends BankAccount {
	long mob;
	public current(String un,double bal,long accno,String bn,long mob ) {
		super(un,bal,accno,bn);
		this.mob=mob;
	}

	public void deposit(int amt) {
		if(amt>0) {
			bal+=amt;
			System.out.println("remaining bal"+bal);
		}else {
			System.out.println("enter valid amt");
		}
		
		
	}
	
	public void withdraw(int amt) {
		if(bal-amt>=500) {
			bal-=amt;
			System.out.println("remaining bal"+bal);
		}else {
			System.out.println("enter valid amt");
		}
	}
	public void details() {
		super.details();
		System.out.println(mob);
	}
	
}
