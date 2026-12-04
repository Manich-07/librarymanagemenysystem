import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

public class IssueRecord {
    private final int bookId;
    private final String bookName;
    private final int studentId;
    private final String studentName;
    private final LocalDate issueDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;
    private int fine;

    public IssueRecord(Book book, Student student, LocalDate issueDate) {
        this.bookId = book.getBookId();
        this.bookName = book.getBookName();
        this.studentId = student.getUserId();
        this.studentName = student.getName();
        this.issueDate = issueDate;
        this.dueDate = issueDate.plusDays(14);
        this.returnDate = null;
        this.fine = 0;
    }

    public int getBookId() {
        return bookId;
    }

    public String getBookName() {
        return bookName;
    }

    public int getStudentId() {
        return studentId;
    }

    public String getStudentName() {
        return studentName;
    }

    public LocalDate getIssueDate() {
        return issueDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    public boolean isReturned() {
        return returnDate != null;
    }

    public int getFine() {
        return fine;
    }

    public int calculateFine(LocalDate date) {
        LocalDate fineDate = isReturned() ? returnDate : date;
        long lateDays = ChronoUnit.DAYS.between(dueDate, fineDate);
        return (int) Math.max(0, lateDays) * 5;
    }

    public void markReturned(LocalDate returnDate) {
        this.returnDate = returnDate;
        this.fine = calculateFine(returnDate);
    }

    @Override
    public String toString() {
        String status = isReturned() ? "Returned on " + returnDate : "Not returned";
        return "Book: " + bookName + " (ID " + bookId + ")"
                + " | Student: " + studentName + " (ID " + studentId + ")"
                + " | Issued: " + issueDate + " | Due: " + dueDate
                + " | " + status + " | Fine: Rs. " + calculateFine(LocalDate.now());
    }
}
