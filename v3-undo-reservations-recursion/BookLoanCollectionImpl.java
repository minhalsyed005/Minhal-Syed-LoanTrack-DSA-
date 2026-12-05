
import java.util.ArrayList;


/*
 * ArrayList was selected for this implementation because it provides
 * efficient indexed access, with get(i) taking O(1) time. Adding a
 * loan at the end is amortized O(1), although resizing can occasionally
 * take O(n) time. Removing a loan by index takes O(n) because subsequent
 * elements must be shifted. Searching for a member also takes O(n)
 * because each loan may need to be checked.
 *
 * A LinkedList provides O(1) insertion at the end when a tail reference
 * is maintained, and O(1) removal when the required node is already
 * located. However, locating a loan by its ID or searching for a member
 * takes O(n) time. Indexed access also takes O(n), since nodes must be
 * traversed sequentially.
 *
 * Therefore, ArrayList is a suitable choice for LoanTrack because it
 * offers constant-time indexed access and efficient average-case
 * insertion at the end. Although removal requires shifting elements,
 * its simpler structure and fast access make it appropriate for this
 * implementation.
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

