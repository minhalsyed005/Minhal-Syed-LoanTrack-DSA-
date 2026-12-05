
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Random;

public class PerformanceBenchmark {

    private static final int WARMUP_ROUNDS = 2;
    private static final int MEASUREMENT_ROUNDS = 5;
    private static final int SEARCHES_PER_ROUND = 1000;

    // Prevents the search results from being ignored by the JVM.
    private static volatile int resultSink = 0;

    // Common interface for the three lookup approaches.
    interface Lookup {
        Book search(String isbn);
    }

    public static void main(String[] args) {

        int[] dataSizes = {100, 1000, 10000};

        System.out.println("LOANTRACK PERFORMANCE BENCHMARK");
        System.out.println("Average successful ISBN lookup time");
        System.out.println("Results are in microseconds per lookup.\n");

        System.out.printf("%-12s %-18s %-18s %-18s%n",
                "Data size", "Linear List", "BST", "HashMap");

        for (int size : dataSizes) {
            runBenchmark(size);
        }
    }

    private static void runBenchmark(int size) {

        // Generate one dataset for all three implementations.
        List<Book> data = new ArrayList<>();

        for (int i = 1; i <= size; i++) {
            String isbn = String.format("%08d", i);
            data.add(new Book(isbn, "Book " + i));
        }

        // Shuffle insertion order to avoid a deliberately
        // unbalanced BST caused by sorted insertion.
        List<Book> shuffledData = new ArrayList<>(data);
        Collections.shuffle(shuffledData, new Random(2026));

        // Build the three lookup structures before timing.
        List<Book> linearList = new ArrayList<>(shuffledData);
        BookCatalogueBST bst = new BookCatalogueBST();
        BookCatalogueMap hashMap = new BookCatalogueMap();

        for (Book book : shuffledData) {
            bst.insert(book);
            hashMap.insert(book);
        }

        // Generate identical successful search queries.
        List<String> queries = new ArrayList<>();
        Random random = new Random(99);

        for (int i = 0; i < SEARCHES_PER_ROUND; i++) {
            queries.add(data.get(random.nextInt(size)).getIsbn());
        }

        // Linear search examines the list until the ISBN matches.
        Lookup linearLookup = isbn -> {
            for (Book book : linearList) {
                if (book.getIsbn().equals(isbn)) {
                    return book;
                }
            }
            return null;
        };

        // Use the existing BST search implementation.
        Lookup bstLookup = bst::search;

        // Use the existing HashMap search implementation.
        Lookup mapLookup = hashMap::search;

        // Warm up all three implementations before measurement.
        warmUp(linearLookup, queries);
        warmUp(bstLookup, queries);
        warmUp(mapLookup, queries);

        // Measure each implementation using the same queries.
        double linearTime = measure(linearLookup, queries);
        double bstTime = measure(bstLookup, queries);
        double mapTime = measure(mapLookup, queries);

        System.out.printf("%-12d %-18.3f %-18.3f %-18.3f%n",
                size, linearTime, bstTime, mapTime);
    }

    private static void warmUp(Lookup lookup, List<String> queries) {

        for (int round = 0; round < WARMUP_ROUNDS; round++) {
            for (String isbn : queries) {
                Book result = lookup.search(isbn);

                if (result != null) {
                    resultSink ^= result.getIsbn().hashCode();
                }
            }
        }
    }

    // Returns average microseconds per successful lookup.
    private static double measure(
            Lookup lookup, List<String> queries) {

        long totalTime = 0;
        int successfulSearches = 0;

        for (int round = 0; round < MEASUREMENT_ROUNDS; round++) {

            int checksum = 0;
            long start = System.nanoTime();

            for (String isbn : queries) {
                Book result = lookup.search(isbn);

                if (result != null) {
                    checksum ^= result.getIsbn().hashCode();
                    successfulSearches++;
                }
            }

            long end = System.nanoTime();

            totalTime += end - start;
            resultSink ^= checksum;
        }

        return totalTime / (successfulSearches * 1000.0);
    }
}
