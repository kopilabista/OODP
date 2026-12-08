
package Week2Workshop;

interface Flyable {
    void fly();
}

class Bird implements Flyable {

    @Override
    public void fly() {
        System.out.println("Bird can fly");
    }
}

class Animal {

    void eat() {
        System.out.println("Animal can eat");
    }
}

class Eagle extends Animal implements Flyable {

    @Override
    public void fly() {
        System.out.println("Eagle can fly high");
    }
}

public class Hybrid_Inheritance {

    public static void main(String[] args) {

        Eagle e = new Eagle();

        e.eat();
        e.fly();
    }
}
