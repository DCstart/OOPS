package com.classroom;

public class BankAccount {

	String un;
	long accountno;
	double bal;
	String bankname;
	public BankAccount(String un, long accountno, double bal, String bankname) {
		super();
		this.un = un;
		this.accountno = accountno;
		this.bal = bal;
		this.bankname = bankname;
	}
	
	public void deposit(int amt) {
		bal+=amt;
	}
	public void withdraw(int amt) {
		bal-=amt;
	}
	public void checkbal() {
		System.out.println(bal);
	}
	
	public void details() {
		System.out.println(un);
		System.out.println(accountno);
		System.out.println(bankname);
	}
}
