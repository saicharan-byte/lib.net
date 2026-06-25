package models;

public class BorrowRecord {
    int userId;
    int bookId;
    String borrowDate;
    String status; // PENDING or RETURNED

    public BorrowRecord(int userId, int bookId, String borrowDate, String status) {
        this.userId = userId;
        this.bookId = bookId;
        this.borrowDate = borrowDate;
        this.status = status;
    }

    public int getUserId() { return userId; }
    public int getBookId() { return bookId; }
    public String getBorrowDate() { return borrowDate; }
    public String getStatus() { return status; }

    public void setStatus(String status) { this.status = status; }

    public String toFileString() {
        return userId + "," + bookId + "," + borrowDate + "," + status;
    }

    public static BorrowRecord fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length < 4) return null;
        return new BorrowRecord(
            Integer.parseInt(parts[0].trim()),
            Integer.parseInt(parts[1].trim()),
            parts[2].trim(),
            parts[3].trim()
        );
    }

    @Override
    public String toString() {
        return "| User:" + userId + " | Book:" + bookId + " | Date:" + borrowDate + " | " + status + " |";
    }
}
