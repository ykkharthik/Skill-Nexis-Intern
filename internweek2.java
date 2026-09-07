import java.util.*;

abstract class Person {
    private String name;
    private int id;

    Person(String n, int i) { name = n; id = i; }
    String getName() { return name; }
    abstract void role();
}

class User extends Person {
    User(String n, int i) { super(n, i); }
    void role() { System.out.println("Library User"); }
}

class Book {
    private int id;
    private String title, author;
    private boolean available = true;

    Book(int i, String t, String a) {
        id = i; title = t; author = a;
    }

    int getId() { return id; }
    String getTitle() { return title; }
    boolean available() { return available; }
    void setAvailable(boolean a) { available = a; }

    void display() {
        System.out.println(id + " | " + title + " | " + author +
                " | " + (available ? "Available" : "Borrowed"));
    }
}

class Library {
    private ArrayList<Book> books = new ArrayList<>();

    void addBook(Book b) {
        books.add(b);
    }

    void borrowBook(int id, User u) {
        for (Book b : books)
            if (b.getId() == id) {
                if (b.available()) {
                    b.setAvailable(false);
                    System.out.println(u.getName() + " borrowed " + b.getTitle());
                } else System.out.println("Book already borrowed");
                return;
            }
        System.out.println("Book not found");
    }

    void returnBook(int id) {
        for (Book b : books)
            if (b.getId() == id) {
                b.setAvailable(true);
                System.out.println(b.getTitle() + " returned");
                return;
            }
        System.out.println("Book not found");
    }

    void display() {
        for (Book b : books) b.display();
    }
}

public class LibraryManagementSystem {
    public static void main(String[] args) {
        Library l = new Library();
        User u = new User("Karthik", 101);

        l.addBook(new Book(1, "Java", "James"));
        l.addBook(new Book(2, "Python", "Guido"));
        l.addBook(new Book(3, "DS", "Mark"));

        l.display();
        l.borrowBook(1, u);
        l.display();
        l.returnBook(1);
        l.display();
    }
}