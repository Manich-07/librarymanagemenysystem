import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    private static final Scanner SCANNER = new Scanner(System.in);
    private static final Library LIBRARY = new Library();
    private static final Librarian LIBRARIAN = new Librarian(1, "Library Administrator");

    public static void main(String[] args) {
        System.out.println("Welcome to the Library Management System.");
        boolean running = true;

        while (running) {
            showMenu();
            int choice = readInt("Choose an option: ");

            switch (choice) {
                case 1:
                    addBook();
                    break;
                case 2:
                    showBooks(LIBRARY.getAllBooks());
                    break;
                case 3:
                    searchBook();
                    break;
                case 4:
                    updateBook();
                    break;
                case 5:
                    deleteBook();
                    break;
                case 6:
                    registerStudent();
                    break;
                case 7:
                    showStudents();
                    break;
                case 8:
                    issueBook();
                    break;
                case 9:
                    returnBook();
                    break;
                case 10:
                    showIssueRecords();
                    break;
                case 11:
                    showFines();
                    break;
                case 12:
                    running = false;
                    System.out.println("Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Enter a number from 1 to 12.");
            }
        }
        SCANNER.close();
    }

    private static void showMenu() {
        System.out.println();
        System.out.println("===== LIBRARY MANAGEMENT SYSTEM =====");
        System.out.println("1. Add Book");
        System.out.println("2. View All Books");
        System.out.println("3. Search Book");
        System.out.println("4. Update Book");
        System.out.println("5. Delete Book");
        System.out.println("6. Register Student");
        System.out.println("7. View All Students");
        System.out.println("8. Issue Book");
        System.out.println("9. Return Book");
        System.out.println("10. View Issued Books");
        System.out.println("11. Calculate Fine");
        System.out.println("12. Exit");
    }

    private static void addBook() {
        int id = readPositiveInt("Book ID: ");
        String name = readNonEmpty("Book name: ");
        String author = readNonEmpty("Author: ");
        if (LIBRARIAN.addBook(LIBRARY, new Book(id, name, author))) {
            System.out.println("Book added.");
        } else {
            System.out.println("Could not add book. Check that the ID is not already in use.");
        }
    }

    private static void showBooks(ArrayList<Book> books) {
        if (books.isEmpty()) {
            System.out.println("No books found.");
            return;
        }
        for (Book book : books) {
            System.out.println(book);
        }
    }

    private static void searchBook() {
        System.out.println("1. Search by ID");
        System.out.println("2. Search by name");
        int searchType = readInt("Choose search type: ");
        if (searchType == 1) {
            Book book = LIBRARY.findBookById(readPositiveInt("Book ID: "));
            if (book == null) {
                System.out.println("Book not found.");
            } else {
                System.out.println(book);
            }
        } else if (searchType == 2) {
            showBooks(LIBRARY.findBooksByName(readNonEmpty("Book name: ")));
        } else {
            System.out.println("Invalid search type.");
        }
    }

    private static void updateBook() {
        int id = readPositiveInt("Book ID to update: ");
        String name = readNonEmpty("New book name: ");
        String author = readNonEmpty("New author: ");
        if (LIBRARIAN.updateBook(LIBRARY, id, name, author)) {
            System.out.println("Book details updated.");
        } else {
            System.out.println("Book not found.");
        }
    }

    private static void deleteBook() {
        int id = readPositiveInt("Book ID to delete: ");
        if (LIBRARIAN.deleteBook(LIBRARY, id)) {
            System.out.println("Book deleted.");
        } else {
            System.out.println("Book not found or currently issued; it cannot be deleted.");
        }
    }

    private static void registerStudent() {
        int id = readPositiveInt("Student ID: ");
        String name = readNonEmpty("Student name: ");
        String contact = readNonEmpty("Contact number: ");
        Student student = new Student(id, name, contact);
        if (LIBRARIAN.registerStudent(LIBRARY, student)) {
            System.out.println("Student registered.");
        } else {
            System.out.println("Could not register student. Check that the ID is not already in use.");
        }
    }

    private static void showStudents() {
        ArrayList<Student> students = LIBRARY.getAllStudents();
        if (students.isEmpty()) {
            System.out.println("No students registered.");
            return;
        }
        for (User student : students) {
            student.displayDetails();
        }
    }

    private static void issueBook() {
        int studentId = readPositiveInt("Student ID: ");
        int bookId = readPositiveInt("Book ID: ");
        Student student = LIBRARY.findStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found. Register the student first.");
        } else if (student.issueBook(LIBRARY, bookId)) {
            System.out.println("Book issued. It is due in 14 days.");
        } else {
            System.out.println("Book not found or it is already issued.");
        }
    }

    private static void returnBook() {
        int studentId = readPositiveInt("Student ID: ");
        int bookId = readPositiveInt("Book ID: ");
        Student student = LIBRARY.findStudentById(studentId);
        if (student == null) {
            System.out.println("Student not found.");
            return;
        }
        IssueRecord record = student.returnBook(LIBRARY, bookId);
        if (record == null) {
            System.out.println("No active issue record found for that student and book.");
        } else {
            System.out.println("Book returned. Fine: Rs. " + record.getFine());
        }
    }

    private static void showIssueRecords() {
        ArrayList<IssueRecord> records = LIBRARY.getAllIssueRecords();
        if (records.isEmpty()) {
            System.out.println("No books have been issued.");
            return;
        }
        for (IssueRecord record : records) {
            System.out.println(record);
        }
    }

    private static void showFines() {
        LocalDate today = LocalDate.now();
        ArrayList<IssueRecord> records = LIBRARY.getAllIssueRecords();
        if (records.isEmpty()) {
            System.out.println("No issue records to calculate.");
            return;
        }
        for (IssueRecord record : records) {
            System.out.println(record.getStudentName() + " - " + record.getBookName()
                    + ": Rs. " + record.calculateFine(today));
        }
        System.out.println("Total fine: Rs. " + LIBRARY.calculateTotalFine(today));
        System.out.println("Fine rate: Rs. 5 per day after the 14-day due date.");
    }

    private static int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException exception) {
                System.out.println("Please enter a whole number.");
            }
        }
    }

    private static int readPositiveInt(String prompt) {
        while (true) {
            int value = readInt(prompt);
            if (value > 0) {
                return value;
            }
            System.out.println("Please enter a positive number.");
        }
    }

    private static String readNonEmpty(String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = SCANNER.nextLine().trim();
            if (!input.isEmpty()) {
                return input;
            }
            System.out.println("This value cannot be empty.");
        }
    }
}
