// Student.java
// Yeh Member class ko EXTEND karta hai (inheritance).
// Students ko max 3 books issue ho sakti hain.

public class Student extends Member {

    public Student(String memberId, String name) {
        super(memberId, name); // parent class (Member) ka constructor call kar rahe hain
    }

    @Override
    public int getMaxBooksAllowed() {
        return 3;
    }

    @Override
    public String getMemberType() {
        return "Student";
    }
}
