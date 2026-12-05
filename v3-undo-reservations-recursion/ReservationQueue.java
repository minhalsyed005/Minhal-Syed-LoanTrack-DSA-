import java.util.LinkedList;
import java.util.Queue;

public class ReservationQueue {

    // Stores reservations in First-In, First-Out (FIFO) order.
    private Queue<Loan> reservations;

    // Initialises an empty reservation queue.
    public ReservationQueue() {
        reservations = new LinkedList<>();
    }
// Adds a new reservation to the back of the queue.
public void addReservation(Loan loan) {
    reservations.add(loan);
}

// Serves and removes the oldest reservation from the queue.
public Loan serveNextReservation() {

    // Check whether the queue is empty.
    if (reservations.isEmpty()) {
        return null;
    }

    // Remove and return the first reservation.
    return reservations.remove();
}
// Checks whether there are any reservations waiting.
public boolean isEmpty() {
    return reservations.isEmpty();
}
// Returns the number of reservations currently waiting.
public int size() {
    return reservations.size();
}


}

