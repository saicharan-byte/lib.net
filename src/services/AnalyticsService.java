package services;

import models.Book;
import models.BorrowRecord;
import dsa.MaxHeap;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AnalyticsService {

    // MOST BORROWED BOOKS
    public void mostBorrowedBooks(ArrayList<BorrowRecord> records, ArrayList<Book> books) {
        // Count borrows per book
        HashMap<Integer, Integer> borrowCount = new HashMap<>();
        for (BorrowRecord r : records) {
            borrowCount.put(r.getBookId(), borrowCount.getOrDefault(r.getBookId(), 0) + 1);
        }

        // Use MaxHeap to extract top books
        MaxHeap heap = new MaxHeap();
        for (Map.Entry<Integer, Integer> entry : borrowCount.entrySet()) {
            heap.insert(entry.getKey(), entry.getValue());
        }

        System.out.println("\n=== Most Borrowed Books ===");
        int rank = 1;
        while (!heap.isEmpty() && rank <= 10) {
            int[] top = heap.extractMax();
            String bookTitle = "Unknown";
            for (Book b : books) {
                if (b.getId() == top[0]) {
                    bookTitle = b.getTitle();
                    break;
                }
            }
            System.out.println(rank + ". " + bookTitle + " - " + top[1] + " borrows");
            rank++;
        }
    }

    // POPULAR CATEGORY
    public void popularCategory(ArrayList<BorrowRecord> records, ArrayList<Book> books) {
        HashMap<String, Integer> categoryCount = new HashMap<>();

        for (BorrowRecord r : records) {
            for (Book b : books) {
                if (b.getId() == r.getBookId()) {
                    categoryCount.put(b.getCategory(),
                        categoryCount.getOrDefault(b.getCategory(), 0) + 1);
                    break;
                }
            }
        }

        System.out.println("\n=== Category Popularity ===");
        String topCategory = "";
        int max = 0;
        for (Map.Entry<String, Integer> entry : categoryCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " borrows");
            if (entry.getValue() > max) {
                max = entry.getValue();
                topCategory = entry.getKey();
            }
        }
        if (!topCategory.isEmpty())
            System.out.println("Most Popular: " + topCategory);
    }

    // USER ACTIVITY
    public void userActivity(ArrayList<BorrowRecord> records) {
        HashMap<Integer, Integer> userCount = new HashMap<>();
        for (BorrowRecord r : records) {
            userCount.put(r.getUserId(), userCount.getOrDefault(r.getUserId(), 0) + 1);
        }

        System.out.println("\n=== User Activity ===");
        for (Map.Entry<Integer, Integer> entry : userCount.entrySet()) {
            System.out.println("User " + entry.getKey() + " : " + entry.getValue() + " transactions");
        }
    }

    // CHART
    public void printAsciiChart(ArrayList<BorrowRecord> records, ArrayList<Book> books) {
        HashMap<String, Integer> borrowCount = new HashMap<>();

        for (BorrowRecord r : records) {
            for (Book b : books) {
                if (b.getId() == r.getBookId()) {
                    borrowCount.put(b.getTitle(),
                        borrowCount.getOrDefault(b.getTitle(), 0) + 1);
                    break;
                }
            }
        }

        if (borrowCount.isEmpty()) {
            System.out.println("No data for chart.");
            return;
        }

        // Find max name length for formatting
        int maxNameLen = 0;
        int maxCount = 0;
        for (Map.Entry<String, Integer> entry : borrowCount.entrySet()) {
            if (entry.getKey().length() > maxNameLen)
                maxNameLen = entry.getKey().length();
            if (entry.getValue() > maxCount)
                maxCount = entry.getValue();
        }

        maxNameLen = Math.min(maxNameLen, 20);

        System.out.println("\n=== Borrow Statistics (Chart) ===");
        System.out.println();
        for (Map.Entry<String, Integer> entry : borrowCount.entrySet()) {
            String name = entry.getKey();
            if (name.length() > 20) name = name.substring(0, 17) + "...";
            StringBuilder bar = new StringBuilder();
            // Scale bars: max 30 characters
            int barLen = maxCount > 0 ? (entry.getValue() * 30 / maxCount) : 0;
            for (int i = 0; i < barLen; i++) bar.append("#");

            System.out.printf("%-" + maxNameLen + "s | %s %d%n", name, bar.toString(), entry.getValue());
        }
        System.out.println();
    }

    // MONTHLY STATS
    public void monthlyStatistics(ArrayList<BorrowRecord> records) {
        HashMap<String, Integer> monthlyCount = new HashMap<>();

        for (BorrowRecord r : records) {
            String month = r.getBorrowDate().substring(0, 7); // YYYY-MM
            monthlyCount.put(month, monthlyCount.getOrDefault(month, 0) + 1);
        }

        System.out.println("\n=== Monthly Statistics ===");
        for (Map.Entry<String, Integer> entry : monthlyCount.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue() + " borrows");
        }
    }
}
