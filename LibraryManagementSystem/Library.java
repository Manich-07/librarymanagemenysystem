import java.time.LocalDate;
import java.util.ArrayList;

public class Library {
    private final ArrayList<Book> books;
    private final ArrayList<Student> students;
    private final ArrayList<IssueRecord> issueRecords;

    public Library() {
        books = new ArrayList<Book>();
        students = new ArrayList<Student>();
        issueRecords = new ArrayList<IssueRecord>();
    }

    public boolean addBook(Book book) {
        if (book == null || book.getBookId() <= 0
                || book.getBookName() == null || book.getBookName().trim().isEmpty()
                || book.getAuthor() == null || book.getAuthor().trim().isEmpty()
                || findBookById(book.getBookId()) != null) {
            return false;
        }
        books.add(book);
        return true;
    }

    public ArrayList<Book> getAllBooks() {
        return new ArrayList<Book>(books);
    }

    public Book findBookById(int bookId) {
        for (Book book : books) {
            if (book.getBookId() == bookId) {
                return book;
            }
        }
        return null;
    }

    public ArrayList<Book> findBooksByName(String bookName) {
        ArrayList<Book> matches = new ArrayList<Book>();
        for (Book book : books) {
            if (book.getBookName().toLowerCase().contains(bookName.toLowerCase())) {
                matches.add(book);
            }
        }
        return matches;
    }

    public boolean updateBook(int bookId, String bookName, String author) {
        Book book = findBookById(bookId);
        if (book == null) {
            return false;
        }
        book.setBookName(bookName);
        book.setAuthor(author);
        return true;
    }

    public boolean deleteBook(int bookId) {
        Book book = findBookById(bookId);
        if (book == null || !book.isAvailable()) {
            return false;
        }
        books.remove(book);
        return true;
    }

    public boolean registerStudent(Student student) {
        if (student == null || student.getUserId() <= 0
                || student.getName() == null || student.getName().trim().isEmpty()
                || student.getContactNumber() == null || student.getContactNumber().trim().isEmpty()
                || findStudentById(student.getUserId()) != null) {
            return false;
        }
        students.add(student);
        return true;
    }

    public ArrayList<Student> getAllStudents() {
        return new ArrayList<Student>(students);
    }

    public Student findStudentById(int studentId) {
        for (Student student : students) {
            if (student.getUserId() == studentId) {
                return student;
            }
        }
        return null;
    }

    public boolean issueBook(int studentId, int bookId) {
        Student student = findStudentById(studentId);
        Book book = findBookById(bookId);
        if (student == null || book == null || !book.isAvailable()) {
            return false;
        }
        book.setAvailable(false);
        issueRecords.add(new IssueRecord(book, student, LocalDate.now()));
        return true;
    }

    public IssueRecord returnBook(int studentId, int bookId) {
        for (IssueRecord record : issueRecords) {
            if (record.getStudentId() == studentId
                    && record.getBookId() == bookId
                    && !record.isReturned()) {
                record.markReturned(LocalDate.now());
                Book book = findBookById(bookId);
                if (book != null) {
                    book.setAvailable(true);
                }
                return record;
            }
        }
        return null;
    }

    public ArrayList<IssueRecord> getAllIssueRecords() {
        return new ArrayList<IssueRecord>(issueRecords);
    }

    public int calculateTotalFine(LocalDate date) {
        int total = 0;
        for (IssueRecord record : issueRecords) {
            total += record.calculateFine(date);
        }
        return total;
    }
}
