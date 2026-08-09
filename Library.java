// Library.java
// Yeh MAIN LOGIC class hai - books aur members ko manage karti hai.
// ArrayList (Java Collections) use kar rahe hain data store karne ke liye.

import java.util.ArrayList;
import java.util.List;

public class Library {
    private List<Book> books;
    private List<Member> members;

    public Library() {
        this.books = new ArrayList<>();
        this.members = new ArrayList<>();
    }

    // ============ BOOK OPERATIONS ============

    public void addBook(Book book) {
        books.add(book);
    }

    public boolean removeBook(int bookId) throws LibraryException {
        Book book = findBookById(bookId);
        if (book == null) {
            throw new LibraryException("Book with ID " + bookId + " not found.");
        }
        if (book.isIssued()) {
            throw new LibraryException("Cannot remove book \"" + book.getTitle() + "\" - it is currently issued.");
        }
        books.remove(book);
        return true;
    }

    public Book findBookById(int bookId) {
        for (Book b : books) {
            if (b.getBookId() == bookId) {
                return b;
            }
        }
        return null;
    }

    public List<Book> searchByTitle(String keyword) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getTitle().toLowerCase().contains(keyword.toLowerCase())) {
                result.add(b);
            }
        }
        return result;
    }

    public List<Book> getAllBooks() {
        return books;
    }

    // ============ MEMBER OPERATIONS ============

    public void addMember(Member member) {
        members.add(member);
    }

    public Member findMemberById(String memberId) {
        for (Member m : members) {
            if (m.getMemberId().equals(memberId)) {
                return m;
            }
        }
        return null;
    }

    public List<Member> getAllMembers() {
        return members;
    }

    // ============ ISSUE / RETURN LOGIC ============

    public void issueBook(int bookId, String memberId) throws LibraryException {
        Book book = findBookById(bookId);
        Member member = findMemberById(memberId);

        if (book == null) {
            throw new LibraryException("Book with ID " + bookId + " not found.");
        }
        if (member == null) {
            throw new LibraryException("Member with ID " + memberId + " not found.");
        }
        if (book.isIssued()) {
            throw new LibraryException("Book \"" + book.getTitle() + "\" is already issued.");
        }
        if (!member.canIssueMoreBooks()) {
            throw new LibraryException(member.getName() + " has reached the max limit of "
                    + member.getMaxBooksAllowed() + " books.");
        }

        book.issueTo(memberId);
        member.incrementBooksIssued();
    }

    public void returnBook(int bookId) throws LibraryException {
        Book book = findBookById(bookId);
        if (book == null) {
            throw new LibraryException("Book with ID " + bookId + " not found.");
        }
        if (!book.isIssued()) {
            throw new LibraryException("Book \"" + book.getTitle() + "\" was not issued.");
        }

        Member member = findMemberById(book.getIssuedToMemberId());
        book.returnBook();
        if (member != null) {
            member.decrementBooksIssued();
        }
    }
}
