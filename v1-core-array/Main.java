public class Main {

    public static void main(String[] args) {

        // Create an empty loan list.
        BookLoanList loanList = new BookLoanList();

        System.out.println("===== LOANTRACK VERSION 1 DEMO =====");

        // Check the initial state.
        System.out.println("\nInitial list size: " + loanList.size());
        System.out.println("Is the list empty? " + loanList.isEmpty());

        // Issue three loans to demonstrate array resizing.
        System.out.println("\n--- Issuing Loans ---");

        loanList.issueLoan(new Loan(101, "M001", "ISBN001", 15));
        loanList.issueLoan(new Loan(102, "M002", "ISBN002", 20));

        System.out.println("Size after two loans: " + loanList.size());

        // The third loan exceeds the initial capacity of two.
        loanList.issueLoan(new Loan(103, "M001", "ISBN003", 10));

        System.out.println("Size after third loan: " + loanList.size());
        System.out.println("A third loan has been added, triggering array resizing.");

        // Issue another loan.
        loanList.issueLoan(new Loan(104, "M003", "ISBN004", 25));

        System.out.println("Size after fourth loan: " + loanList.size());

        // Find all loans belonging to member M001.
        System.out.println("\n--- Finding Loans for Member M001 ---");

        Loan[] memberLoans = loanList.findByMember("M001");

        for (int i = 0; i < memberLoans.length; i++) {
            System.out.println(memberLoans[i]);
        }

        System.out.println("Total loans found: " + memberLoans.length);

        // Return loan 102.
        System.out.println("\n--- Returning Loan 102 ---");

        loanList.returnLoan(102);
System.out.println("Loan 103 and subsequent loans have shifted left.");
        System.out.println("Size after returning loan: " + loanList.size());

        // Check the remaining loans.
        System.out.println("\n--- Remaining Active Loans ---");

        Loan[] remainingLoans = loanList.findByMember("M001");

        for (int i = 0; i < remainingLoans.length; i++) {
            System.out.println(remainingLoans[i]);
        }
// Check that loan 104 is still present after loan 102 was removed.
Loan[] otherMemberLoans = loanList.findByMember("M003");

System.out.println("Checking remaining loan for member M003:");

for (int i = 0; i < otherMemberLoans.length; i++) {
    System.out.println(otherMemberLoans[i]);
}
        // Check the final list state.
        System.out.println("\n--- Final List Status ---");

        System.out.println("Total active loans: " + loanList.size());
        System.out.println("Is the list empty? " + loanList.isEmpty());
// Test returning a loan that does not exist.
System.out.println("\n--- Edge Case 1: Non-existent Loan ---");

loanList.returnLoan(999);

System.out.println("Size after attempting to return loan 999: "
        + loanList.size());
        // Test searching for a member with no active loans.
System.out.println("\n--- Edge Case 2: Unknown Member ---");

Loan[] unknownMemberLoans = loanList.findByMember("M999");

System.out.println("Loans found for member M999: "
        + unknownMemberLoans.length);
        // Return all remaining loans.
        loanList.returnLoan(101);
        loanList.returnLoan(103);
        loanList.returnLoan(104);

        System.out.println("Size after returning all loans: " + loanList.size());
        System.out.println("Is the list empty now? " + loanList.isEmpty());
        // Test returning a loan when the list is empty.
System.out.println("\n--- Edge Case 3: Returning from Empty List ---");

loanList.returnLoan(101);

System.out.println("Size after attempting return on empty list: "
        + loanList.size());

System.out.println("Is the list still empty? " + loanList.isEmpty());

        System.out.println("\n===== DEMO COMPLETED =====");
    }
}