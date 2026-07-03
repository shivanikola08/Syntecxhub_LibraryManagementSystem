public class Book {

    int id;
    String title;
    String author;

    public Book(int id, String title, String author) {
        this.id = id;
        this.title = title;
        this.author = author;
    }

    public void displayBook() {
        System.out.println("Book ID : " + id);
        System.out.println("Book Title : " + title);
        System.out.println("Author : " + author);
        System.out.println("---------------------------");
    }
}