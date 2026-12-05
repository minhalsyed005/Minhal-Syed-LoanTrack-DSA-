

public class Loan {
    




    // Private fields: these store the information about a loan.
    private int loanId;
    private String memberId;
    private String isbn;
    private int dueDate;

    // Constructor: creates a Loan object with the supplied details.
    public Loan(int loanId, String memberId, String isbn, int dueDate) {
        this.loanId = loanId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.dueDate = dueDate;
    }

    // Accessor methods (getters).
    public int getLoanId() {
        return loanId;
    }

    public String getMemberId() {
        return memberId;
    }

    public String getIsbn() {
        return isbn;
    }

    public int getDueDate() {
        return dueDate;
    }

    // Displays the loan details clearly.
    @Override
    public String toString() {
        return "Loan ID: " + loanId
                + ", Member ID: " + memberId
                + ", ISBN: " + isbn
                + ", Due Date: " + dueDate;
    }
}
