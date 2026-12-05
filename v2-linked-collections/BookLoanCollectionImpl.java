
import java.util.ArrayList;


/*
 * Big-O Comparison: ArrayList vs Singly Linked List
 *
 * ArrayList provides O(1) indexed access because elements can be
 * accessed directly by their index. Adding a loan at the end is
 * amortized O(1), although occasional resizing can take O(n).
 * Removing a loan by ID takes O(n) because the list must be searched
 * and subsequent elements shifted. Searching for all loans belonging
 * to a member also takes O(n).
 *
 * A singly linked list does not support direct indexed access.
 * Inserting a loan at the end takes O(1) when a tail reference is
 * maintained. However, finding a loan by ID takes O(n) because nodes
 * must be traversed sequentially. Once the target node and its
 * previous node are located, removing it takes O(1) because only
 * the links need to be updated. Searching for all loans belonging
 * to a member also takes O(n).
 *
 * Therefore, ArrayList is suitable when fast indexed access is
 * important, while a singly linked list is useful when frequent
 * insertions and removals are required and the relevant node is
 * already located.
 */


public class BookLoanCollectionImpl {
    
    // Stores active loans using Java's built-in ArrayList.
    private ArrayList<Loan> loans;

    // Initialises an empty collection of loans.
    public BookLoanCollectionImpl() {
        loans = new ArrayList<>();
    }

    // Adds a new loan to the ArrayList.
    public void issueLoan(Loan loan) {
        loans.add(loan);
    }

    // Removes a loan using its unique loan ID.
    public void returnLoan(int loanId) {

        // Search for the loan with the matching ID.
        for (int i = 0; i < loans.size(); i++) {

            if (loans.get(i).getLoanId() == loanId) {

                // Remove the matching loan and shift remaining elements.
                loans.remove(i);

                // Stop after removing the loan.
                return;
            }
        }
    }
    // Finds and returns all active loans belonging to a member.
    public Loan[] findByMember(String memberId) {

        // Create an array to store matching loans.
        Loan[] matchingLoans = new Loan[loans.size()];

        // Tracks the number of matching loans found.
        int count = 0;

        // Check every loan in the ArrayList.
        for (int i = 0; i < loans.size(); i++) {

            if (loans.get(i).getMemberId().equals(memberId)) {

                // Store each matching loan.
                matchingLoans[count] = loans.get(i);
                count++;
            }
        }

        // Return an array containing only the matching loans.
        return java.util.Arrays.copyOf(matchingLoans, count);
    }

        // Returns the number of active loans.
    public int size() {
        return loans.size();
    }

    // Checks whether the collection contains no loans.
    public boolean isEmpty() {
        return loans.isEmpty();
    }



}

