// Main.java
// Yeh program ka ENTRY POINT hai - jab bhi program run hoga, yahin se shuru hoga.
// Ek simple text-menu dikhata hai jisse user options choose kar sake.

import java.util.List;
import java.util.Scanner;

public class Main {
    private static Library library = new Library();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        // Program shuru hote hi purana saved data load karo
        FileHandler.loadBooks(library);
        FileHandler.loadMembers(library);

        System.out.println("========================================");
        System.out.println("   LIBRARY MANAGEMENT SYSTEM");
        System.out.println("========================================");

        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> addBook();
                case "2" -> addMember();
                case "3" -> issueBook();
                case "4" -> returnBook();
                case "5" -> viewAllBooks();
                case "6" -> viewAllMembers();
                case "7" -> searchBook();
                case "8" -> removeBook();
                case "0" -> {
                    // exit karne se pehle data save kar do
                    FileHandler.saveBooks(library.getAllBooks());
                    FileHandler.saveMembers(library.getAllMembers());
                    System.out.println("Data saved. Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\n---------------- MENU ----------------");
        System.out.println("1. Add Book");
        System.out.println("2. Add Member");
        System.out.println("3. Issue Book");
        System.out.println("4. Return Book");
        System.out.println("5. View All Books");
        System.out.println("6. View All Members");
        System.out.println("7. Search Book by Title");
        System.out.println("8. Remove Book");
        System.out.println("0. Exit (auto-saves data)");
        System.out.print("Enter choice: ");
    }

    private static void addBook() {
        try {
            System.out.print("Enter Book ID (number): ");
            int id = Integer.parseInt(scanner.nextLine().trim());

            if (library.findBookById(id) != null) {
                System.out.println("A book with this ID already exists.");
                return;
            }

            System.out.print("Enter Title: ");
            String title = scanner.nextLine().trim();

            System.out.print("Enter Author: ");
            String author = scanner.nextLine().trim();

            library.addBook(new Book(id, title, author));
            System.out.println("Book added successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid ID - please enter a number.");
        }
    }

    private static void addMember() {
        System.out.print("Enter Member ID (e.g. M1, F1): ");
        String id = scanner.nextLine().trim();

        if (library.findMemberById(id) != null) {
            System.out.println("A member with this ID already exists.");
            return;
        }

        System.out.print("Enter Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Member type - Student or Faculty? (S/F): ");
        String type = scanner.nextLine().trim().toUpperCase();

        Member member;
        if (type.equals("F")) {
            member = new Faculty(id, name);
        } else {
            member = new Student(id, name);
        }
        library.addMember(member);
        System.out.println("Member added successfully!");
    }

    private static void issueBook() {
        try {
            System.out.print("Enter Book ID to issue: ");
            int bookId = Integer.parseInt(scanner.nextLine().trim());

            System.out.print("Enter Member ID: ");
            String memberId = scanner.nextLine().trim();

            library.issueBook(bookId, memberId);
            System.out.println("Book issued successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid Book ID - please enter a number.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void returnBook() {
        try {
            System.out.print("Enter Book ID to return: ");
            int bookId = Integer.parseInt(scanner.nextLine().trim());

            library.returnBook(bookId);
            System.out.println("Book returned successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid Book ID - please enter a number.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }

    private static void viewAllBooks() {
        List<Book> books = library.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books in the library yet.");
            return;
        }
        System.out.println("\n--- ALL BOOKS ---");
        for (Book b : books) {
            System.out.println(b);
        }
    }

    private static void viewAllMembers() {
        List<Member> members = library.getAllMembers();
        if (members.isEmpty()) {
            System.out.println("No members registered yet.");
            return;
        }
        System.out.println("\n--- ALL MEMBERS ---");
        for (Member m : members) {
            System.out.println(m);
        }
    }

    private static void searchBook() {
        System.out.print("Enter title keyword: ");
        String keyword = scanner.nextLine().trim();
        List<Book> results = library.searchByTitle(keyword);

        if (results.isEmpty()) {
            System.out.println("No books found matching \"" + keyword + "\".");
            return;
        }
        System.out.println("\n--- SEARCH RESULTS ---");
        for (Book b : results) {
            System.out.println(b);
        }
    }

    private static void removeBook() {
        try {
            System.out.print("Enter Book ID to remove: ");
            int bookId = Integer.parseInt(scanner.nextLine().trim());
            library.removeBook(bookId);
            System.out.println("Book removed successfully!");
        } catch (NumberFormatException e) {
            System.out.println("Invalid Book ID - please enter a number.");
        } catch (LibraryException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
