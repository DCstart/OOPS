package Inheritance;

public class TelegramExe {
	public static void main(String[] args) {
		TelegramV1 v1=new TelegramV1();
		v1.msg();
		System.out.println("-----");
		TelegramV2 v2=new TelegramV2();
		v2.msg();
		v2.call();
		System.out.println("-----");
		TelegramV3 v3=new TelegramV3();
		v3.msg();
		v3.call();
		v3.videoCall();
		System.out.println("-----");
		
	}
}
