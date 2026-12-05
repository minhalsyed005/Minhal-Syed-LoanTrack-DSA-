
public class BookLoanList {

    // Array that stores all active Loan objects.
    private Loan[] loans;

    // Tracks the number of active loans.
    private int size;

    // Constructor: creates an initially empty array.
    public BookLoanList() {
        loans = new Loan[2];
        size = 0;
    }

    // Adds a new loan to the list.
    public void issueLoan(Loan loan) {

        // Check if the array is full.
        if (size == loans.length) {
            resize();
        }

        // Add the new loan to the array.
        loans[size] = loan;

        // Increase the number of active loans.
        size++;
    }

    // Doubles the array capacity when it becomes full.
    private void resize() {

        // Create a new array with double the capacity.
        Loan[] newLoans = new Loan[loans.length * 2];

        // Copy all existing loans into the new array.
        for (int i = 0; i < size; i++) {
            newLoans[i] = loans[i];
        }

        // Replace the old array with the bigger array.
        loans = newLoans;
    }

    
    // Removes a loan using its loan ID.
    public void returnLoan(int loanId) {

        // Search for the loan with the matching ID.
        for (int i = 0; i < size; i++) {

            if (loans[i].getLoanId() == loanId) {

                // Shift subsequent loans one position to the left.
                for (int j = i; j < size - 1; j++) {
                    loans[j] = loans[j + 1];
                }

                // Clear the last occupied position.
                loans[size - 1] = null;

                // Reduce the number of active loans.
                size--;

                // Stop after successfully removing the loan.
                return;
            }
        }
    }
    // Finds and returns all active loans belonging to a member.
    public Loan[] findByMember(String memberId) {

        // First, count how many loans belong to this member.
        int count = 0;

        for (int i = 0; i < size; i++) {
            if (loans[i].getMemberId().equals(memberId)) {
                count++;
            }
        }

        // Create an array large enough to store all matching loans.
        Loan[] matchingLoans = new Loan[count];

        // Reset the count to use it as the insertion position.
        int index = 0;

        // Search again and copy every matching loan into the new array.
        for (int i = 0; i < size; i++) {
            if (loans[i].getMemberId().equals(memberId)) {
                matchingLoans[index] = loans[i];
                index++;
            }
        }

        // Return all loans found for this member.
        return matchingLoans;
    }
    // Returns the number of active loans.
    public int size() {
        return size;
    }

    // Checks whether the list contains any active loans.
    public boolean isEmpty() {
        return size == 0;
    }
}
