// LibraryException.java
// Custom exception - jab library-specific error aaye (jaise book na milna),
// yeh generic Exception se zyada meaningful error message deta hai.
// Custom exceptions banana OOP + exception handling dono dikhata hai.

public class LibraryException extends Exception {
    public LibraryException(String message) {
        super(message);
    }
}
