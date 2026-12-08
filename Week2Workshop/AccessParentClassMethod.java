
package Week2Workshop;

class Vehicles {

    void start() {
        System.out.println("The vehicle is starting");
    }
}

class Cars extends Vehicles {

    @Override
    void start() {

        super.start(); // Calls parent class method

        System.out.println("The car is starting");
    }
}

public class AccessParentClassMethod {

    public static void main(String[] args) {

        Cars c = new Cars();

        c.start();
    }
}
