package services;

import models.Book;
import models.BorrowRecord;
import models.User;
import filehandling.FileHandler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AdminService {

    // ==================== GENERATE REPORT ====================
    public void generateReport(ArrayList<Book> books, ArrayList<BorrowRecord> records, ArrayList<User> users) {
        StringBuilder report = new StringBuilder();

        report.append("===== LIBRARY REPORT =====\n\n");

        // Total statistics
        report.append("Total Books: ").append(books.size()).append("\n");

        int totalQty = 0, totalAvail = 0;
        for (Book b : books) {
            totalQty += b.getQuantity();
            totalAvail += b.getAvailable();
        }
        report.append("Total Copies: ").append(totalQty).append("\n");
        report.append("Available Copies: ").append(totalAvail).append("\n");
        report.append("Borrowed Copies: ").append(totalQty - totalAvail).append("\n");
        report.append("Total Users: ").append(users.size()).append("\n");
        report.append("Total Borrow Records: ").append(records.size()).append("\n");

        // Pending borrows
        int pending = 0;
        int returned = 0;
        for (BorrowRecord r : records) {
            if (r.getStatus().equals("PENDING")) pending++;
            else returned++;
        }
        report.append("Pending Borrows: ").append(pending).append("\n");
        report.append("Returned: ").append(returned).append("\n");

        // Top category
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

        String topCategory = "N/A";
        int max = 0;
        for (Map.Entry<String, Integer> entry : categoryCount.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                topCategory = entry.getKey();
            }
        }
        report.append("Top Category: ").append(topCategory).append("\n");

        // Most borrowed book
        HashMap<Integer, Integer> borrowCount = new HashMap<>();
        for (BorrowRecord r : records) {
            borrowCount.put(r.getBookId(), borrowCount.getOrDefault(r.getBookId(), 0) + 1);
        }

        String topBook = "N/A";
        max = 0;
        for (Map.Entry<Integer, Integer> entry : borrowCount.entrySet()) {
            if (entry.getValue() > max) {
                max = entry.getValue();
                for (Book b : books) {
                    if (b.getId() == entry.getKey()) {
                        topBook = b.getTitle();
                        break;
                    }
                }
            }
        }
        report.append("Most Borrowed: ").append(topBook).append("\n");

        report.append("\n===== END OF REPORT =====\n");

        // Save to file
        FileHandler.saveReport(report.toString());

        // Also display on console
        System.out.println("\n" + report.toString());
    }
}
