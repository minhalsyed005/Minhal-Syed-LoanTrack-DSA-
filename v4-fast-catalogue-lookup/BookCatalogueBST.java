
import java.util.ArrayList;
import java.util.List;



public class BookCatalogueBST {

        // Represents one node in the Binary Search Tree.
    private static class Node {
        private Book book;
private Node left;
private Node right;

        private Node(Book book) {
            this.book = book;
            this.left = null;
            this.right = null;
        }
    }

    // Stores the root node of the catalogue.
    private Node root;

    // Creates an empty book catalogue.
    public BookCatalogueBST() {
        root = null;
    }
    // Inserts a book into the Binary Search Tree.
    public void insert(Book book) {
        root = insertRecursive(root, book);
    }

    // Recursively finds the correct position for a new book.
    private Node insertRecursive(Node current, Book book) {

        // If the position is empty, create a new node.
        if (current == null) {
            return new Node(book);
        }

        // Compare ISBN values to maintain BST ordering.
        int comparison = book.getIsbn().compareTo(current.book.getIsbn());

        if (comparison < 0) {
            // Smaller ISBN values go to the left.
            current.left = insertRecursive(current.left, book);

        } else if (comparison > 0) {
            // Larger ISBN values go to the right.
            current.right = insertRecursive(current.right, book);

        } else {
            // Replace the existing book if the ISBN already exists.
            current.book = book;
        }

        return current;
    }

        // Searches for a book using its ISBN.
    public Book search(String isbn) {

        Node current = root;

        // Continue searching until the book is found or the tree ends.
        while (current != null) {

            int comparison = isbn.compareTo(current.book.getIsbn());

            if (comparison == 0) {
                // Return the book when the ISBN matches.
                return current.book;

            } else if (comparison < 0) {
                // Search the left subtree for a smaller ISBN.
                current = current.left;

            } else {
                // Search the right subtree for a larger ISBN.
                current = current.right;
            }
        }

        // Return null if the ISBN does not exist.
        return null;
    }
    // Returns all books in ascending ISBN order.
    public List<Book> inOrderTraversal() {
        List<Book> books = new ArrayList<>();
        inOrderRecursive(root, books);
        return books;
    }

    // Recursively visits the left subtree, current book, then right subtree.
    private void inOrderRecursive(Node current, List<Book> books) {
        if (current == null) {
            return;
        }

        inOrderRecursive(current.left, books);
        books.add(current.book);
        inOrderRecursive(current.right, books);
    }







}

