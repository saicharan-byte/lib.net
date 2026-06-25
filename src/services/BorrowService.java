package services;

import models.Book;
import models.BorrowRecord;
import dsa.WaitingQueue;
import filehandling.FileHandler;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;

public class BorrowService {

    private ArrayList<BorrowRecord> records;
    private WaitingQueue waitingQueue;
    private static final int FINE_PER_DAY = 5;
    private static final int BORROW_DAYS = 14; // 2 weeks

    public BorrowService() {
        records = FileHandler.loadBorrows();
        waitingQueue = new WaitingQueue();
    }

    // BORROW BOOK
    public void borrowBook(int userId, int bookId, BookService bookService) {
        Book book = bookService.searchBook(bookId);
        if (book == null) return;

        // Check if user already has this book borrowed (PENDING)
        for (BorrowRecord r : records) {
            if (r.getUserId() == userId && r.getBookId() == bookId && r.getStatus().equals("PENDING")) {
                System.out.println("[Error] You already have this book borrowed!");
                return;
            }
        }

        if (book.getAvailable() <= 0) {
            System.out.println("No copies available. Adding you to waiting queue...");
            if (!waitingQueue.isWaiting(userId, bookId)) {
                waitingQueue.enqueue(userId, bookId);
                System.out.println("Added to waiting queue. Position: " + waitingQueue.size());
            } else {
                System.out.println("You are already in the waiting queue.");
            }
            return;
        }

        // Reduce available count
        book.setAvailable(book.getAvailable() - 1);
        bookService.saveBooksToFile();

        // Create borrow record
        String borrowDate = LocalDate.now().format(DateTimeFormatter.ISO_LOCAL_DATE);
        BorrowRecord record = new BorrowRecord(userId, bookId, borrowDate, "PENDING");
        records.add(record);
        FileHandler.saveBorrows(records);

        System.out.println("Book borrowed successfully!");
        System.out.println("  Book: " + book.getTitle());
        System.out.println("  Due date: " + LocalDate.now().plusDays(BORROW_DAYS));
    }

    // RETURN BOOK
    public void returnBook(int userId, int bookId, BookService bookService) {
        BorrowRecord found = null;
        for (BorrowRecord r : records) {
            if (r.getUserId() == userId && r.getBookId() == bookId && r.getStatus().equals("PENDING")) {
                found = r;
                break;
            }
        }

        if (found == null) {
            System.out.println("[Error] No pending borrow record found!");
            return;
        }

        // Calculate fine
        int fine = calculateFine(found.getBorrowDate());

        // Update record
        found.setStatus("RETURNED");
        FileHandler.saveBorrows(records);

        // Increase available count
        Book book = bookService.searchBook(bookId);
        if (book != null) {
            book.setAvailable(book.getAvailable() + 1);
            bookService.saveBooksToFile();
        }

        System.out.println("Book returned successfully!");
        if (fine > 0) {
            System.out.println("Late return fine: Rs." + fine);
        } else {
            System.out.println("No fine. Returned on time!");
        }

        // Check waiting queue
        if (!waitingQueue.isEmpty()) {
            int[] next = waitingQueue.peek();
            if (next != null && next[1] == bookId) {
                waitingQueue.dequeue();
                System.out.println("[Notify] User " + next[0] + " can now borrow this book.");
            }
        }
    }

    // FINE CALCULATION
    public int calculateFine(String borrowDateStr) {
        try {
            LocalDate borrowDate = LocalDate.parse(borrowDateStr);
            LocalDate dueDate = borrowDate.plusDays(BORROW_DAYS);
            LocalDate today = LocalDate.now();

            if (today.isAfter(dueDate)) {
                long lateDays = ChronoUnit.DAYS.between(dueDate, today);
                int fine = (int) lateDays * FINE_PER_DAY;
                return fine;
            }
        } catch (Exception e) {
            System.out.println("[Error] Invalid date format: " + borrowDateStr);
        }
        return 0;
    }

    // DISPLAY
    public void displayBorrowHistory(int userId) {
        System.out.println("\n=== Borrow History for User " + userId + " ===");
        boolean found = false;
        for (BorrowRecord r : records) {
            if (r.getUserId() == userId) {
                System.out.println(r);
                found = true;
            }
        }
        if (!found) System.out.println("No borrow records found.");
    }

    public void displayAllBorrows() {
        if (records.isEmpty()) {
            System.out.println("No borrow records.");
            return;
        }

        System.out.println("\n--- All Borrow Records ---");
        System.out.printf("%-8s %-9s %-14s %-10s%n", "UserID", "BookID", "Borrow Date", "Status");
        System.out.println("-------------------------------------------");
        for (BorrowRecord r : records) {
            System.out.printf("%-8d %-9d %-14s %-10s%n",
                r.getUserId(), r.getBookId(), r.getBorrowDate(), r.getStatus());
        }
    }

    public void displayWaitingQueue() {
        waitingQueue.display();
    }

    public ArrayList<BorrowRecord> getAllRecords() {
        return records;
    }

    public void reload() {
        records = FileHandler.loadBorrows();
    }
}
