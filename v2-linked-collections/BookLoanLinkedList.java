



public class BookLoanLinkedList {

    // Represents one node in the linked list.
    private static class Node {
        private Loan loan;
        private Node next;

        // Creates a node containing a loan.
        public Node(Loan loan) {
            this.loan = loan;
            this.next = null;
        }
    }

    // References to the first and last nodes.
    private Node head;
    private Node tail;

    // Tracks the number of active loans.
    private int size;

    // Initialises an empty linked list.
    public BookLoanLinkedList() {
        head = null;
        tail = null;
        size = 0;
    }
        // Adds a new loan to the end of the linked list.
    public void issueLoan(Loan loan) {

        // Create a new node for the loan.
        Node newNode = new Node(loan);

        // If the list is empty, the new node becomes both head and tail.
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            // Link the new node after the current tail.
            tail.next = newNode;

            // Update tail to point to the new last node.
            tail = newNode;
        }

        // Increase the number of active loans.
        size++;
    }
        // Removes a loan using its unique loan ID.
    public void returnLoan(int loanId) {

        Node current = head;
        Node previous = null;

        // Search for the loan with the matching ID.
        while (current != null) {

            if (current.loan.getLoanId() == loanId) {

                // If the first node is being removed, update head.
                if (previous == null) {
                    head = current.next;
                } else {
                    // Otherwise, link the previous node to the next node.
                    previous.next = current.next;
                }

                // If the last node is removed, update tail.
                if (current == tail) {
                    tail = previous;
                }

                // Reduce the number of active loans.
                size--;

                // Stop after successfully removing the loan.
                return;
            }

            previous = current;
            current = current.next;
        }
    }
        // Finds and returns all active loans belonging to a member.
    public Loan[] findByMember(String memberId) {

        // First, count how many loans belong to this member.
        int count = 0;
        Node current = head;

        while (current != null) {
            if (current.loan.getMemberId().equals(memberId)) {
                count++;
            }
            current = current.next;
        }

        // Create an array with exactly enough space for the matches.
        Loan[] matchingLoans = new Loan[count];

        // Reset current to search the linked list again.
        current = head;
        int index = 0;

        // Copy every matching loan into the result array.
        while (current != null) {
            if (current.loan.getMemberId().equals(memberId)) {
                matchingLoans[index] = current.loan;
                index++;
            }
            current = current.next;
        }

        return matchingLoans;
    }
        // Returns the number of active loans in the linked list.
    public int size() {
        return size;
    }

    // Checks whether the linked list contains no active loans.
    public boolean isEmpty() {
        return size == 0;
    }
}
