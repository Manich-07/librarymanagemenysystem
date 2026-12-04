public class Student extends User {
    private String contactNumber;

    public Student(int studentId, String name, String contactNumber) {
        super(studentId, name);
        this.contactNumber = contactNumber;
    }

    public String getContactNumber() {
        return contactNumber;
    }

    public void setContactNumber(String contactNumber) {
        this.contactNumber = contactNumber;
    }

    public boolean issueBook(Library library, int bookId) {
        return library.issueBook(getUserId(), bookId);
    }

    public IssueRecord returnBook(Library library, int bookId) {
        return library.returnBook(getUserId(), bookId);
    }

    @Override
    public void displayDetails() {
        System.out.println("Student ID: " + getUserId()
                + " | Name: " + getName()
                + " | Contact: " + contactNumber);
    }
}
