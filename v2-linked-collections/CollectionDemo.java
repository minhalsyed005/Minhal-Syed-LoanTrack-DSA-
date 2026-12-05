public class CollectionDemo {


    public static void main(String[] args) {

        // Create an ArrayList-based loan collection.
        BookLoanCollectionImpl list = new BookLoanCollectionImpl();

        // Test the initial state.
        System.out.println("=== ARRAYLIST IMPLEMENTATION TESTS ===");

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
    }

}