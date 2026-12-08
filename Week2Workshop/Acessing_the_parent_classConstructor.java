
package Week2Workshop;

class Animals {

    Animals() {
        System.out.println("The animal is created");
    }
}

class dogs extends Animals {

    dogs() {
        super();

        System.out.println("the dog is created");
    }
}

public class Acessing_the_parent_classConstructor {

    public static void main(String[] args) {

        dogs d = new dogs();

    }
}
