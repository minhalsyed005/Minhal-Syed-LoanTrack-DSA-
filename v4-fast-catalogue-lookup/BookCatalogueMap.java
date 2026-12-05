import java.util.HashMap;

public class BookCatalogueMap {
        // Stores books using their ISBN as the unique key.
    private HashMap<String, Book> books;
        // Creates an empty book catalogue.
    public BookCatalogueMap() {
        books = new HashMap<>();
    }
        // Adds a book to the catalogue using its ISBN.
    public void insert(Book book) {
        books.put(book.getIsbn(), book);
    }
        // Finds a book using its ISBN.
    public Book search(String isbn) {
        return books.get(isbn);
    }
    
    
}
