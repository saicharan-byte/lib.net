package services;

import models.Book;
import dsa.SortingAlgorithms;

import java.util.ArrayList;

public class SortingService {

    // SORT BY TITLE (Merge Sort)
    public ArrayList<Book> sortByTitle(ArrayList<Book> books) {
        System.out.println("[Using Merge Sort]");
        ArrayList<Book> sorted = SortingAlgorithms.mergeSort(new ArrayList<>(books), "title");
        displaySorted(sorted, "Title");
        return sorted;
    }

    // SORT BY YEAR (Quick Sort)
    public ArrayList<Book> sortByYear(ArrayList<Book> books) {
        System.out.println("[Using Quick Sort]");
        ArrayList<Book> sorted = new ArrayList<>(books);
        SortingAlgorithms.quickSort(sorted, 0, sorted.size() - 1, "year");
        displaySorted(sorted, "Year");
        return sorted;
    }

    // SORT BY POPULARITY (Heap Sort)
    public ArrayList<Book> sortByPopularity(ArrayList<Book> books) {
        System.out.println("[Using Heap Sort]");
        ArrayList<Book> sorted = new ArrayList<>(books);
        SortingAlgorithms.heapSort(sorted);
        displaySorted(sorted, "Popularity");
        return sorted;
    }

    // SORT BY ID (Radix Sort)
    public ArrayList<Book> sortById(ArrayList<Book> books) {
        System.out.println("[Using Radix Sort]");
        ArrayList<Book> sorted = new ArrayList<>(books);
        SortingAlgorithms.radixSort(sorted);
        displaySorted(sorted, "Book ID");
        return sorted;
    }

    // DISPLAY
    private void displaySorted(ArrayList<Book> books, String criterion) {
        System.out.println("\n=== Books Sorted by " + criterion + " ===");
        System.out.printf("%-6s %-22s %-18s %-6s%n", "ID", "Title", "Author", "Year");
        System.out.println("----------------------------------------------------");
        for (Book b : books) {
            System.out.printf("%-6d %-22s %-18s %-6d%n",
                b.getId(), b.getTitle(), b.getAuthor(), b.getYear());
        }
    }
}
