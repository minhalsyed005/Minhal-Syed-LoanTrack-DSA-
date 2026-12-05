public class Book {

    private final String isbn;
    private final String title;

    // Creates a book with its ISBN and title.
    public Book(String isbn, String title) {
        this.isbn = isbn;
        this.title = title;
    }

    // Returns the book's ISBN.
    public String getIsbn() {
        return isbn;
    }

    // Returns the book's title.
    public String getTitle() {
        return title;
    }

    // Displays the book details.
    @Override
    public String toString() {
        return "ISBN: " + isbn + ", Title: " + title;
    }
}


