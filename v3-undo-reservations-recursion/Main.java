
public class Main {

    public static void main(String[] args) {

        BookLoanLinkedList list = new BookLoanLinkedList();

        System.out.println("=== VERSION 3: UNDO, RESERVATIONS AND RECURSION TESTS ===");

        // Test 1: Empty list
        System.out.println("\nTEST 1: Initial state");
        System.out.println("Size: " + list.size());
        System.out.println("Is empty: " + list.isEmpty());

        // Test 2: Issue loans
        System.out.println("\nTEST 2: Issue four loans");

        list.issueLoan(new Loan(101, "M001", "ISBN-A", 10));
        list.issueLoan(new Loan(102, "M002", "ISBN-B", 12));
        list.issueLoan(new Loan(103, "M001", "ISBN-C", 15));
        list.issueLoan(new Loan(104, "M003", "ISBN-D", 18));

        System.out.println("Size after issuing: " + list.size());

        // Test 3: Find all loans belonging to one member
        System.out.println("\nTEST 3: Find loans for M001");

        Loan[] matches = list.findByMember("M001");

        for (Loan loan : matches) {
            System.out.println(loan);
        }

        System.out.println("Matches found: " + matches.length);

        // Test 4: Search for a member with no loans
        System.out.println("\nTEST 4: Unknown member");

        Loan[] missing = list.findByMember("M999");
        System.out.println("Matches found: " + missing.length);

        // Test 5: Remove a middle node
        System.out.println("\nTEST 5: Return middle loan 102");

        list.returnLoan(102);
        System.out.println("Size: " + list.size());

        // Test 6: Remove the head node
        System.out.println("\nTEST 6: Return first loan 101");

        list.returnLoan(101);
        System.out.println("Size: " + list.size());

        // Test 7: Remove the tail node
        System.out.println("\nTEST 7: Return last loan 104");

        list.returnLoan(104);
        System.out.println("Size: " + list.size());

        // Test 8: Return a non-existent loan
        System.out.println("\nTEST 8: Return unknown loan 999");

        list.returnLoan(999);
        System.out.println("Size should remain 1: " + list.size());

        // Test 9: Remove the final remaining loan
        System.out.println("\nTEST 9: Remove final loan");

        list.returnLoan(103);
        System.out.println("Size: " + list.size());
        System.out.println("Is empty: " + list.isEmpty());

        // Test 10: Attempt removal from an empty list
        System.out.println("\nTEST 10: Return from empty list");

        list.returnLoan(103);
        System.out.println("Size: " + list.size());

        // Test 11: Reuse the list after it becomes empty
        System.out.println("\nTEST 11: Issue loan after emptying list");

        list.issueLoan(new Loan(105, "M004", "ISBN-E", 20));

        System.out.println("Size: " + list.size());
        System.out.println("Is empty: " + list.isEmpty());


// TEST 12: Test the Undo feature.
System.out.println("\n=== TEST 12: UNDO RETURNED LOANS ===");

// Four loans were previously returned.
// Undo should restore them in reverse return order.
System.out.println("Size before undo: " + list.size());

list.undoLastReturn();
System.out.println("Size after first undo: " + list.size());

list.undoLastReturn();
System.out.println("Size after second undo: " + list.size());

list.undoLastReturn();
System.out.println("Size after third undo: " + list.size());

list.undoLastReturn();
System.out.println("Size after fourth undo: " + list.size());

// Test undo when the Stack is empty.
System.out.println("\nTesting undo with an empty Stack:");
list.undoLastReturn();


// Verify that the original loans have been restored.
System.out.println("\n=== VERIFY RESTORED LOAN IDs ===");

System.out.println("Loans for M001:");
for (Loan loan : list.findByMember("M001")) {
    System.out.println(loan);
}

System.out.println("Loans for M002:");
for (Loan loan : list.findByMember("M002")) {
    System.out.println(loan);
}

System.out.println("Loans for M003:");
for (Loan loan : list.findByMember("M003")) {
    System.out.println(loan);
}

System.out.println("Loans for M004:");
for (Loan loan : list.findByMember("M004")) {
    System.out.println(loan);
}

// TEST 13: Test recursive overdue loan counting.
System.out.println("\n=== RECURSIVE OVERDUE LOAN TESTS ===");

// Test 1: No loans overdue (due date equals current date).
System.out.println("Overdue loans on day 10: " + list.countOverdue(10));

// Test 2: Some loans overdue.
System.out.println("Overdue loans on day 15: " + list.countOverdue(15));

// Test 3: All active loans overdue.
System.out.println("Overdue loans on day 21: " + list.countOverdue(21));

// Test 4: Empty linked list.
BookLoanLinkedList emptyList = new BookLoanLinkedList();
System.out.println("Overdue loans in empty list: " + emptyList.countOverdue(21));



        
// TEST 14: Test reservation queue using three reservations.
System.out.println("\n=== TEST 13: RESERVATION FIFO TEST ===");

ReservationQueue reservationQueue = new ReservationQueue();

// Add three reservations in order.
reservationQueue.addReservation(new Loan(301, "M101", "ISBN-A", 30));
reservationQueue.addReservation(new Loan(302, "M102", "ISBN-B", 35));
reservationQueue.addReservation(new Loan(303, "M103", "ISBN-C", 40));

System.out.println("Reservations waiting: " + reservationQueue.size());

// Serve reservations and check their order.
System.out.println("First served: " + reservationQueue.serveNextReservation().getLoanId());
System.out.println("Second served: " + reservationQueue.serveNextReservation().getLoanId());
System.out.println("Third served: " + reservationQueue.serveNextReservation().getLoanId());

// Check that the queue is now empty.
System.out.println("Queue empty: " + reservationQueue.isEmpty());

// Test serving from an empty queue.
System.out.println("Serving from empty queue: " + reservationQueue.serveNextReservation());






        System.out.println("\n=== TESTS COMPLETED ===");
    }
}
