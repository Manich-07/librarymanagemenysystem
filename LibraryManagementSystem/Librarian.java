public class Librarian extends User {
    public Librarian(int librarianId, String name) {
        super(librarianId, name);
    }

    public boolean addBook(Library library, Book book) {
        return library.addBook(book);
    }

    public boolean updateBook(Library library, int bookId, String bookName, String author) {
        return library.updateBook(bookId, bookName, author);
    }

    public boolean deleteBook(Library library, int bookId) {
        return library.deleteBook(bookId);
    }

    public boolean registerStudent(Library library, Student student) {
        return library.registerStudent(student);
    }

    @Override
    public void displayDetails() {
        System.out.println("Librarian ID: " + getUserId() + " | Name: " + getName());
    }
}
