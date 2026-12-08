package Week2Workshop;

class Animal{
	void sound() {
		System.out.println("Animals make the sound");
	}
}

class dog extends Animal{
	@Override
	void sound() {
		System.out.println("Dog makes the sound bhau bhau");
	}
}
class cat extends Animal{
	@Override
	void sound() {
		System.out.println("Cat makes the sound meow");
	}
}

public class Hierarchial_Inheritance {
	public static void main(String[]args) {
		dog d = new dog();
		cat c = new cat();
		d.sound();
		c.sound();
		
	}

}
