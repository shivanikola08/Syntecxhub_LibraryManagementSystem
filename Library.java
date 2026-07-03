import java.util.ArrayList;

public class Library {

    ArrayList<Book> books = new ArrayList<>();

    // Add Book
    public void addBook(Book book) {
        books.add(book);
        System.out.println("Book Added Successfully!");
    }

    // View Books
    public void viewBooks() {
        if (books.isEmpty()) {
            System.out.println("No Books Available.");
        } else {
            for (Book book : books) {
                book.displayBook();
            }
        }
    }

    // Search Book
    public void searchBook(int id) {
        for (Book book : books) {
            if (book.id == id) {
                System.out.println("Book Found!");
                book.displayBook();
                return;
            }
        }
        System.out.println("Book Not Found.");
    }

    // Remove Book
    public void removeBook(int id) {
        for (int i = 0; i < books.size(); i++) {
            if (books.get(i).id == id) {
                books.remove(i);
                System.out.println("Book Removed Successfully!");
                return;
            }
        }
        System.out.println("Book Not Found.");
    }
}
