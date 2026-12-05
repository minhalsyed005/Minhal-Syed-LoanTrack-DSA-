public class Loan {

    private int loanId;
    private String memberId;
    private String isbn;
    private int dueDate;

    public Loan(int loanId, String memberId, String isbn, int dueDate) {
        this.loanId = loanId;
        this.memberId = memberId;
        this.isbn = isbn;
        this.dueDate = dueDate;
    }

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

    @Override
    public String toString() {
        return "Loan ID: " + loanId
                + ", Member ID: " + memberId
                + ", ISBN: " + isbn
                + ", Due Date: " + dueDate;
    }
}