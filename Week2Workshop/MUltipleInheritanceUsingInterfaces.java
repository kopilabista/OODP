package Week2Workshop;

interface readable {
    void read();
}

interface writable {
    void write();
}

class Books implements readable, writable {

    @Override
    public void read() {
        System.out.println("You should study very hard");
    }

    @Override
    public void write() {
        System.out.println("You should write your thoughts");
    }
}

public class MUltipleInheritanceUsingInterfaces {

    public static void main(String[] args) {

        // Create Books object
        Books b = new Books();

        // Call both methods
        b.read();
        b.write();
    }
}