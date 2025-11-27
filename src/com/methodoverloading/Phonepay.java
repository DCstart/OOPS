package com.methodoverloading;

public class Phonepay {

	public void send(int amt) {
		System.out.println("sending amt: "+amt);
	}
	public void send(String msg) {
		System.out.println("sending msg: "+msg);
	}
}
