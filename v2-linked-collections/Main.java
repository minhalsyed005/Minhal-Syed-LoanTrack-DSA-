
public class Main {

    public static void main(String[] args) {

        BookLoanLinkedList list = new BookLoanLinkedList();

        System.out.println("=== VERSION 2: LINKED LIST TESTS ===");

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

        System.out.println("\n=== TESTS COMPLETED ===");
    }
}
