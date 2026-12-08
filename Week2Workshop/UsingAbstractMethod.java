
package Week2Workshop;

abstract class shape {

    abstract void area();

}

class circle extends shape {

    double radius = 4.5;

    @Override
    void area() {

        double result = 3.14 * radius * radius;

        System.out.println("The area of the circle is: " + result);
    }
}

class Rectangle extends shape {

    int length = 10;
    int breadth = 5;

    @Override
    void area() {

        double result = length * breadth;

        System.out.println("The area of the rectangle is: " + result);
    }
}

public class UsingAbstractMethod {

    public static void main(String[] args) {

        circle c = new circle();
        Rectangle r = new Rectangle();

        c.area();
        r.area();
    }
}
