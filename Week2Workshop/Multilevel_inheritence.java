
package Week2Workshop;

class Person {
	String name = "Kopila";
	String age = "21";

    void displayinfo() {
        System.out.println("My name is Kopila Bista"+ name);
        System.out.println(age);
    }
}

class Employee extends Person {
	String name = "Aavash";

    void displayRole() {
        System.out.println("My friend Avash is my employee"+ name);
    }
}
class Manager extends Employee {
	String Department = "IT";

    void displayDepartment() {
        System.out.println("Department"+ Department);
    }
}

public class Multilevel_inheritence {

    public static void main(String[] args) {

        Manager c = new Manager();

        c.displayinfo();
        c.displayRole();
        c.displayDepartment();
    }
}
