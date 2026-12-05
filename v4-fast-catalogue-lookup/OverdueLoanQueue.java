import java.util.PriorityQueue;
import java.util.Comparator;

public class OverdueLoanQueue {

    // Stores loans according to their due dates.
    private PriorityQueue<Loan> overdueLoans;

    // Creates a priority queue where the earliest due date has highest priority.
    public OverdueLoanQueue() {
        overdueLoans = new PriorityQueue<>(
            Comparator.comparingInt(Loan::getDueDate)
        );
    }

    // Adds a loan to the priority queue.
    public void addLoan(Loan loan) {
        overdueLoans.offer(loan);
    }

    // Returns the most overdue loan without removing it.
    public Loan peekMostOverdue() {
        return overdueLoans.peek();
    }
}

