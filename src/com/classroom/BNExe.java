package com.classroom;

public class BNExe {

	public static void main(String[] args) {
		BankAccount bn=new BankAccount("DC",64332245L,500,"SBI");
		//bn.deposit(300);
		bn.details();
		bn.deposit(300);
		bn.checkbal();
	}
}
