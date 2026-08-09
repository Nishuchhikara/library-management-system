# Library Management System (Java)

A console-based Library Management System built to demonstrate core Java
OOP concepts: classes, inheritance, abstraction, encapsulation,
polymorphism, custom exceptions, collections, and file I/O.

## Features
- Add / remove / search books
- Register members (Student or Faculty — each with a different book limit)
- Issue and return books, with validation (limits, already-issued checks)
- Data automatically saved to `data/books.txt` and `data/members.txt`
  and reloaded next time you run the program

## Project Structure
```
LibraryManagementSystem/
├── src/
│   ├── Book.java            -> represents a single book
│   ├── Member.java           -> abstract base class for library members
│   ├── Student.java          -> extends Member (max 3 books)
│   ├── Faculty.java          -> extends Member (max 8 books)
│   ├── Library.java          -> core logic (add/issue/return/search)
│   ├── FileHandler.java      -> saves/loads data to .txt files
│   ├── LibraryException.java -> custom exception class
│   └── Main.java             -> menu-driven console app (entry point)
└── README.md
```

## How to Run

You need Java installed (JDK 11 or newer). Check with:
```
java -version
javac -version
```

**Step 1 — Compile:**
Open a terminal inside the `LibraryManagementSystem` folder and run:
```
javac -d bin src/*.java
```
This compiles all `.java` files into a `bin` folder.

**Step 2 — Run:**
```
java -cp bin Main
```

**Step 3 — Use the menu:**
The program shows a numbered menu (Add Book, Add Member, Issue Book,
etc.). Type a number and press Enter to use a feature. Choosing `0`
saves your data and exits.

Next time you run the program, your previously added books and members
will load automatically from the `data/` folder.

## OOP Concepts Demonstrated (for your resume/interview talking points)
- **Encapsulation** — private fields in `Book`/`Member` with public getters/setters
- **Abstraction** — `Member` is an abstract class with an abstract method
- **Inheritance** — `Student` and `Faculty` extend `Member`
- **Polymorphism** — each subclass implements `getMaxBooksAllowed()` differently
- **Exception Handling** — custom `LibraryException` for domain-specific errors
- **File I/O** — persists data between runs using `FileReader`/`FileWriter`
- **Collections** — `ArrayList<Book>` and `ArrayList<Member>` to store data
