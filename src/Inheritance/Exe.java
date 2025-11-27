package Inheritance;

public class Exe {
	public static void main(String[] args) {
		Animal ani=new Animal();
		ani.eat();
		ani.sleep();
		System.out.println("-------");
		Cat c1=new Cat();
		c1.eat();
		c1.sleep();
		c1.Catsound();
		System.out.println("-------");
		Dog d1=new Dog();
		d1.eat();
		d1.sleep();
		d1.Dogsound();
	}
}
