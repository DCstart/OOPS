package ConstructorChaining;

public class Exe {

	public static void main(String[] args) {
		Employee e1=new Employee("dc",1,9876543123L,98765.012);
		e1.details();
		System.out.println("----------");
		Student s1=new Student("ut",2,5323678L,345678.68);
		s1.StudentDetails();
	}
}
