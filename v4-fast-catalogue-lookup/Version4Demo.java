public class Version4Demo {

    public static void main(String[] args) {

        // ---------------------------------
        // 1. TESTING THE BINARY SEARCH TREE
        // ---------------------------------

        System.out.println("===== BINARY SEARCH TREE =====");

        BookCatalogueBST bst = new BookCatalogueBST();

        bst.insert(new Book("978003", "Java Programming"));
        bst.insert(new Book("978001", "Data Structures"));
        bst.insert(new Book("978002", "Algorithms"));

        System.out.println("Searching for ISBN 978002:");
        System.out.println(bst.search("978002"));


// Test searching for an ISBN that does not exist.
System.out.println("\nSearching for a missing ISBN:");
System.out.println(bst.search("999999"));

// Test inserting a duplicate ISBN.
bst.insert(new Book("978002", "Updated Algorithms Edition"));

System.out.println("\nSearching after duplicate ISBN insertion:");
System.out.println(bst.search("978002"));








        System.out.println("\nBooks in ascending ISBN order:");

        for (Book book : bst.inOrderTraversal()) {
            System.out.println(book);
        }

        // ---------------------------------
        // 2. TESTING THE HASHMAP
        // ---------------------------------

        System.out.println("\n===== HASHMAP =====");

        BookCatalogueMap map = new BookCatalogueMap();

        map.insert(new Book("978004", "Software Engineering"));
        map.insert(new Book("978005", "Artificial Intelligence"));




// Test searching for an ISBN that does not exist.
System.out.println("\nSearching for a missing ISBN in HashMap:");
System.out.println(map.search("999999"));

// Test inserting a duplicate ISBN into the HashMap.
map.insert(new Book("978005", "Updated Artificial Intelligence"));

// Confirm that the existing entry has been updated.
System.out.println("\nSearching after duplicate ISBN insertion:");
System.out.println(map.search("978005"));




        System.out.println("Searching for ISBN 978005:");
        System.out.println(map.search("978005"));

        // ---------------------------------
        // 3. TESTING THE PRIORITY QUEUE
        // ---------------------------------

        System.out.println("\n===== PRIORITY QUEUE =====");

        OverdueLoanQueue queue = new OverdueLoanQueue();

        queue.addLoan(new Loan(101, "M01", "978003", 20261120));
        queue.addLoan(new Loan(102, "M02", "978001", 20261110));
        queue.addLoan(new Loan(103, "M03", "978002", 20261125));

        System.out.println("Most overdue loan:");

        System.out.println(queue.peekMostOverdue());


        // Test adding another loan with an earlier due date.
queue.addLoan(new Loan(104, "M04", "978006", 20261105));

// Confirm that the queue now identifies the earliest due date.
System.out.println("\nMost overdue loan after adding another loan:");
System.out.println(queue.peekMostOverdue());

// Test that peeking does not remove the most overdue loan.
System.out.println("\nPeeking again to confirm the loan remains in the queue:");
System.out.println(queue.peekMostOverdue());

// Test the behaviour of an empty priority queue.
OverdueLoanQueue emptyQueue = new OverdueLoanQueue();

System.out.println("\nTesting an empty priority queue:");
System.out.println(emptyQueue.peekMostOverdue());



    }
}

