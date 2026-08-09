// FileHandler.java
// Yeh class file I/O handle karti hai - taaki data program band karne ke
// baad bhi save rahe (persistence). Books aur Members alag-alag .txt files me save honge.

import java.io.*;
import java.util.List;

public class FileHandler {
    private static final String BOOKS_FILE = "data/books.txt";
    private static final String MEMBERS_FILE = "data/members.txt";

    // data/ folder na ho to bana do
    public static void ensureDataFolderExists() {
        File dir = new File("data");
        if (!dir.exists()) {
            dir.mkdirs();
        }
    }

    public static void saveBooks(List<Book> books) {
        ensureDataFolderExists();
        try (PrintWriter writer = new PrintWriter(new FileWriter(BOOKS_FILE))) {
            for (Book b : books) {
                writer.println(b.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving books: " + e.getMessage());
        }
    }

    public static void saveMembers(List<Member> members) {
        ensureDataFolderExists();
        try (PrintWriter writer = new PrintWriter(new FileWriter(MEMBERS_FILE))) {
            for (Member m : members) {
                writer.println(m.toFileString());
            }
        } catch (IOException e) {
            System.out.println("Error saving members: " + e.getMessage());
        }
    }

    public static void loadBooks(Library library) {
        File file = new File(BOOKS_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.trim().isEmpty()) {
                    library.addBook(Book.fromFileString(line));
                }
            }
        } catch (IOException e) {
            System.out.println("Error loading books: " + e.getMessage());
        }
    }

    public static void loadMembers(Library library) {
        File file = new File(MEMBERS_FILE);
        if (!file.exists()) return;

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split(",");
                String memberId = parts[0];
                String name = parts[1];
                String type = parts[2];
                int booksIssued = Integer.parseInt(parts[3]);

                Member member;
                if (type.equals("Faculty")) {
                    member = new Faculty(memberId, name);
                } else {
                    member = new Student(memberId, name);
                }
                for (int i = 0; i < booksIssued; i++) {
                    member.incrementBooksIssued();
                }
                library.addMember(member);
            }
        } catch (IOException e) {
            System.out.println("Error loading members: " + e.getMessage());
        }
    }
}
