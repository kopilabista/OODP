
package Workshopweek1;

public class Book {

    String title;
    String author;
    int year;


    public Book(String title, String author, int year) {
        this.title = title;
        this.author = author;
        this.year = year;
    }

    @Override
    public String toString() {
        return "Title: " + title +
               ", Author: " + author +
               ", Year: " + year;
    }

    public static void main(String[] args) {

        Book b1 = new Book("Java Programming", "James", 2020);

        System.out.println(b1);
    }
}
