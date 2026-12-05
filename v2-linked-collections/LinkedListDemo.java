public class LinkedListDemo {
    
    public static void main(String[] args) {



        // Create a custom singly linked-list of loans.
        BookLoanLinkedList list = new BookLoanLinkedList();

        // Test the initial state.
        System.out.println("=== SINGLY LINKED LIST TESTS ===");
        System.out.println("Initial size: " + list.size());
        System.out.println("Is the list empty? " + list.isEmpty());


        // Test issuing four loans.
        System.out.println("\n=== TEST: ISSUE LOANS ===");

        list.issueLoan(new Loan(201, "M001", "ISBN-A", 10));
        list.issueLoan(new Loan(202, "M002", "ISBN-B", 12));
        list.issueLoan(new Loan(203, "M001", "ISBN-C", 15));
        list.issueLoan(new Loan(204, "M003", "ISBN-D", 20));

        System.out.println("Size after issuing four loans: " + list.size());
        System.out.println("Is the list empty? " + list.isEmpty());


                // Test finding all loans belonging to member M001.
        System.out.println("\n=== TEST: FIND LOANS BY MEMBER ===");

        Loan[] memberLoans = list.findByMember("M001");

        System.out.println("Loans found for M001: " + memberLoans.length);

        for (Loan loan : memberLoans) {
            System.out.println(loan);
        }


                // Test returning a loan.
        System.out.println("\n=== TEST: RETURN A LOAN ===");

        list.returnLoan(202);

        System.out.println("Size after returning loan 202: " + list.size());

        // Check that the returned loan is no longer found.
        Loan[] remainingLoans = list.findByMember("M002");

        System.out.println("Loans remaining for M002: " + remainingLoans.length);


                // Test searching for a member with no loans.
        System.out.println("\n=== TEST: UNKNOWN MEMBER ===");

        Loan[] unknownMemberLoans = list.findByMember("M999");

        System.out.println("Loans found for M999: " + unknownMemberLoans.length);

        // Test returning a loan that does not exist.
        System.out.println("\n=== TEST: RETURN UNKNOWN LOAN ===");

        list.returnLoan(999);

        System.out.println("Size after attempting to return unknown loan: " + list.size());
    


                // Test removing the first node (head).
        System.out.println("\n=== TEST: REMOVE HEAD NODE ===");

        list.returnLoan(201);

        System.out.println("Size after removing head node: " + list.size());

        // Test removing the last node (tail).
        System.out.println("\n=== TEST: REMOVE TAIL NODE ===");

        list.returnLoan(204);

        System.out.println("Size after removing tail node: " + list.size());

        // Test adding a new loan after removing the tail.
        System.out.println("\n=== TEST: ISSUE LOAN AFTER TAIL REMOVAL ===");

        list.issueLoan(new Loan(205, "M004", "ISBN-E", 25));

        System.out.println("Size after issuing new loan: " + list.size());

        Loan[] newMemberLoans = list.findByMember("M004");

        System.out.println("Loans found for M004: " + newMemberLoans.length);

// Test removing all remaining loans until the list is empty.
System.out.println("\n=== TEST: REMOVE ALL REMAINING LOANS ===");

list.returnLoan(203);
list.returnLoan(205);

System.out.println("Final list size: " + list.size());
System.out.println("Is the list empty? " + list.isEmpty());


    
    }



}
