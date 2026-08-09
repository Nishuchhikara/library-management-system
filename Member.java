// Member.java
// Yeh ek ABSTRACT class hai - matlab isse directly object nahi bana sakte.
// Student aur Faculty dono isse INHERIT karenge (OOP ka core concept).
// Har member type ka apna "max books allowed" limit hoga - yeh POLYMORPHISM dikhata hai.

public abstract class Member {
    protected String memberId;
    protected String name;
    protected int booksIssuedCount;

    public Member(String memberId, String name) {
        this.memberId = memberId;
        this.name = name;
        this.booksIssuedCount = 0;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getName() {
        return name;
    }

    public int getBooksIssuedCount() {
        return booksIssuedCount;
    }

    public void incrementBooksIssued() {
        booksIssuedCount++;
    }

    public void decrementBooksIssued() {
        if (booksIssuedCount > 0) {
            booksIssuedCount--;
        }
    }

    // Abstract method - har subclass (Student/Faculty) ko ise apne
    // hisaab se implement karna PADEGA. Yeh abstraction ka example hai.
    public abstract int getMaxBooksAllowed();

    public abstract String getMemberType();

    public boolean canIssueMoreBooks() {
        return booksIssuedCount < getMaxBooksAllowed();
    }

    @Override
    public String toString() {
        return String.format("[%s] %s (%s) -- Books issued: %d/%d",
                memberId, name, getMemberType(), booksIssuedCount, getMaxBooksAllowed());
    }

    public String toFileString() {
        return memberId + "," + name + "," + getMemberType() + "," + booksIssuedCount;
    }
}
