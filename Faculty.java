// Faculty.java
// Yeh bhi Member class ko EXTEND karta hai.
// Faculty members ko max 8 books issue ho sakti hain (students se zyada).

public class Faculty extends Member {

    public Faculty(String memberId, String name) {
        super(memberId, name);
    }

    @Override
    public int getMaxBooksAllowed() {
        return 8;
    }

    @Override
    public String getMemberType() {
        return "Faculty";
    }
}
