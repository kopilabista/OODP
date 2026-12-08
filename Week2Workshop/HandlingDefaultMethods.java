package Week2Workshop;

interface A {
    default void show() {
        System.out.println("This is interface A");
    }
}

interface B {
    default void show() {
        System.out.println("This is interface B");
    }
}

class C implements A, B {

    @Override
    public void show() {

        A.super.show();
        B.super.show();

        System.out.println("This is class C");
    }
}

public class HandlingDefaultMethods {

    public static void main(String[] args) {

        C c = new C();
        c.show();
    }
}