package ConstructorChaining.thiscall;

public class FBexe {

	public static void main(String[] args) {
		FB f1=new FB("dc",1234,98765432L,23);
		f1.details();
		System.out.println("--------------");
		FB f2=new FB("uz",2341,45678432L,24,"ut@gmail");
		f2.details();
	}
}
