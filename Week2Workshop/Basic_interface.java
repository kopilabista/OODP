package Week2Workshop;

interface Runnable {
    void run();
}

class cars implements Runnable {

    @Override
    public void run() {
        System.out.println("the car is running");
    }
}

public class Basic_interface {
    public static void main(String[] args) {

        cars c = new cars();
        c.run();
    }
}