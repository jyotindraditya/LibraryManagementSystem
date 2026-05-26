package LibraryManagementSystem;

import java.util.ArrayList;
import java.util.Scanner;

// Book Class
class Book {
    int id;
    String name;
    boolean issued;

    Book(int id, String name) {
        this.id = id;
        this.name = name;
        this.issued = false;
    }

    void display() {
        String status = issued ? "Issued" : "Available";
        System.out.println(id + " - " + name + " (" + status + ")");
    }
}

// Student Class
class Student {
    int id;
    String name;
    ArrayList<Book> borrowedBooks = new ArrayList<>();

    Student(int id, String name) {
        this.id = id;
        this.name = name;
    }

    void display() {
        System.out.println("Student ID: " + id);
        System.out.println("Student Name: " + name);

        if (borrowedBooks.isEmpty()) {
            System.out.println("No borrowed books");
        } else {
            System.out.println("Borrowed Books:");
            for (Book b : borrowedBooks) {
                System.out.println("- " + b.name);
            }
        }
    }
}

// Main Class
public class lib {

    static ArrayList<Book> books = new ArrayList<>();
    static ArrayList<Student> students = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    // Add Book
    static void addBook() {
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Name: ");
        String name = sc.nextLine();

        books.add(new Book(id, name));

        System.out.println("Book Added Successfully!");
    }

    // View Books
    static void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book b : books) {
            b.display();
        }
    }

    // Add Student
    static void addStudent() {
        System.out.print("Enter Student ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Student Name: ");
        String name = sc.nextLine();

        students.add(new Student(id, name));

        System.out.println("Student Added Successfully!");
    }

    // Issue Book
    static void issueBook() {
        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();

        System.out.print("Enter Student ID: ");
        int studentId = sc.nextInt();

        Book selectedBook = null;
        Student selectedStudent = null;

        for (Book b : books) {
            if (b.id == bookId) {
                selectedBook = b;
            }
        }

        for (Student s : students) {
            if (s.id == studentId) {
                selectedStudent = s;
            }
        }

        if (selectedBook == null || selectedStudent == null) {
            System.out.println("Book or Student not found.");
            return;
        }

        if (selectedBook.issued) {
            System.out.println("Book already issued.");
            return;
        }

        selectedBook.issued = true;
        selectedStudent.borrowedBooks.add(selectedBook);

        System.out.println("Book Issued Successfully!");
    }

    // Return Book
    static void returnBook() {
        System.out.print("Enter Book ID: ");
        int bookId = sc.nextInt();

        for (Student s : students) {
            for (Book b : s.borrowedBooks) {
                if (b.id == bookId) {
                    b.issued = false;
                    s.borrowedBooks.remove(b);

                    System.out.println("Book Returned Successfully!");
                    return;
                }
            }
        }

        System.out.println("Book not found.");
    }

    // Main Method
    public static void main(String[] args) {

        while (true) {

            System.out.println("\nLIBRARY MANAGEMENT SYSTEM");
            System.out.println("1. Add Book");
            System.out.println("2. View Books");
            System.out.println("3. Add Student");
            System.out.println("4. Issue Book");
            System.out.println("5. Return Book");
            System.out.println("6. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    addBook();
                    break;

                case 2:
                    viewBooks();
                    break;

                case 3:
                    addStudent();
                    break;

                case 4:
                    issueBook();
                    break;

                case 5:
                    returnBook();
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid Choice.");
            }
        }
    }
}