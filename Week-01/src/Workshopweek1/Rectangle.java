
package Workshopweek1;

public class Rectangle {

    double width;
    double height;

    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }


    @Override
    public String toString() {
        return "Rectangle Width: " + width +
               ", Height: " + height;
    }
    public static void main(String[] args) {

        Rectangle r1 = new Rectangle(10, 5);

        System.out.println(r1);
    }
}
