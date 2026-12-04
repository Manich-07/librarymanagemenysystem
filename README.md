# Library Management System

A beginner-friendly, menu-driven console application written in Core Java. It uses `ArrayList` for in-memory storage, so its data is reset when the program exits. It does not use a database, file storage, or external libraries.

## Project structure

```text
project-folder/
├── Book.java
├── User.java
├── Student.java
├── Librarian.java
├── IssueRecord.java
├── Library.java
├── Main.java
└── README.md
```

The Java files are in the default package to keep the first project easy to compile and run.


# Library Management System

## Features
- Add Books
- Manage Students
- Issue Books
- Return Books
- Manage Librarians

Updated directly from GitHub website.




## Classes and OOP concepts

### `Book`

Represents one book with a book ID, name, author, and availability flag. Its fields are private and accessed through public getters and setters, which demonstrates **encapsulation**. `toString()` gives a readable line for the console.

Example: `new Book(101, "The Hobbit", "J. R. R. Tolkien")` creates an available book.

### `User`

An abstract parent class for people who use the system. It stores a private ID and name with public getters and setters. The abstract `displayDetails()` method requires each kind of user to provide its own display behavior. This demonstrates **abstraction** and provides the parent type for **inheritance**.

### `Student`

Extends `User` and adds a contact number. It overrides `displayDetails()` and provides `issueBook()` and `returnBook()` methods that ask the `Library` to perform the operations. This demonstrates **inheritance** and **method overriding**.

Example: a `Student` calls `student.issueBook(library, 101)`; the library checks registration and availability before creating a record.

### `Librarian`

Extends `User` and overrides `displayDetails()`. Its `addBook()`, `updateBook()`, `deleteBook()`, and `registerStudent()` methods delegate management work to `Library`. This also demonstrates **inheritance** and **method overriding**.

### `IssueRecord`

Stores a snapshot of the book and student IDs/names, issue date, due date, return date, and fine. The due date is 14 days after issue. `calculateFine(date)` charges Rs. 5 for each day after the due date; a returned book is calculated using its actual return date.

### `Library`

Owns three `ArrayList`s: books, students, and issue records. It handles duplicate ID checks, searching, book updates/deletion, registration, issuing, returning, availability changes, and total fine calculation. A book that is currently issued cannot be deleted.

### `Main`

Contains the menu and console input/output. It calls the other classes to perform each operation. In `showStudents()`, each `Student` is handled through a `User` reference and the overridden `displayDetails()` method is selected at runtime; this demonstrates **polymorphism**.

## Simple UML class diagram

```text
             <<abstract>>
                User
       - userId: int
       - name: String
       + displayDetails()
          /           \
         /             \
    Student          Librarian
    - contactNumber    + addBook()
    + issueBook()      + updateBook()
    + returnBook()     + deleteBook()
         \               /
          \             /
              Library
      - books: ArrayList<Book>
      - students: ArrayList<Student>
      - issueRecords: ArrayList<IssueRecord>
               |
               +---- Book
               |
               +---- IssueRecord
```

## Build and run in VS Code

1. Install a JDK (Java 8 or later) and the **Extension Pack for Java** in VS Code.
2. Open the folder containing `Main.java` in VS Code.
3. Open `Main.java`. Use **Run Java** above `main`, or open VS Code's integrated terminal in the project folder.
4. To compile and run from the integrated terminal, make sure its current directory is the folder containing the Java files:

   ```text
   javac *.java
   java Main
   ```

5. Follow the numbered menu. For example, add a book and student before issuing the book.

The source uses `LocalDate`, which is available starting in Java 8. `javac` creates `.class` files in the same folder; those files are generated output and are not needed to edit the source.

## Sample session

```text
===== LIBRARY MANAGEMENT SYSTEM =====
1. Add Book
...
12. Exit
Choose an option: 1
Book ID: 101
Book name: The Hobbit
Author: J. R. R. Tolkien
Book added.

Choose an option: 6
Student ID: 7
Student name: Asha
Contact number: 9876543210
Student registered.

Choose an option: 8
Student ID: 7
Book ID: 101
Book issued. It is due in 14 days.
```

The due date is based on the computer's current date. To keep the example simple, fine calculation is available from the menu and the return operation also prints any fine.

## Development phases

1. **Project structure:** Seven separate Java source files; each public class is in the matching file.
2. **Book and User:** Added book information and a shared abstract user type.
3. **Student and Librarian:** Added their distinct details, overridden display methods, and simple operation methods.
4. **IssueRecord:** Added dates, a 14-day loan period, and late fine calculation.
5. **Library:** Added ArrayList storage and the core operations and validation.
6. **Main:** Connected the operations to the 12-option `Scanner` menu.
7. **Testing checklist:** Try duplicate or non-positive book/student IDs, searching by ID and name, updating and deleting books, issuing an unavailable book, returning a book, and viewing records/fines. Invalid numeric menu input is rejected and requested text fields cannot be blank.
