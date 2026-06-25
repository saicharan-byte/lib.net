package filehandling;

import models.User;
import models.Book;
import models.BorrowRecord;

import java.io.*;
import java.sql.*;
import java.util.ArrayList;

/**
 * FileHandler — now backed by PostgreSQL (librarynet database).
 * All method signatures remain the same so services work without changes.
 * Falls back to .txt files if the database connection fails.
 */
public class FileHandler {

    private static final String DATA_DIR = "data/";

    // ==================== USER OPERATIONS ====================
    public static ArrayList<User> loadUsers() {
        ArrayList<User> users = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT id, name, email, password, role FROM users ORDER BY id")) {

            while (rs.next()) {
                User user = new User(
                    rs.getInt("id"),
                    rs.getString("name"),
                    rs.getString("email"),
                    rs.getString("password"),
                    rs.getString("role")
                );
                users.add(user);
            }
            System.out.println("  [DB] Loaded " + users.size() + " users from PostgreSQL");
        } catch (SQLException e) {
            System.out.println("  [DB Fallback] Loading users from file: " + e.getMessage());
            return loadUsersFromFile();
        }
        return users;
    }

    public static void saveUsers(ArrayList<User> users) {
        try (Connection conn = DatabaseManager.getConnection()) {
            // Use upsert: delete all and re-insert (simple approach matching file behavior)
            conn.setAutoCommit(false);

            try (Statement stmt = conn.createStatement()) {
                // Temporarily disable FK checks by deferring
                stmt.execute("DELETE FROM users WHERE id NOT IN (SELECT DISTINCT user_id FROM borrow_records)");
            }

            // Upsert each user
            String upsert = "INSERT INTO users (id, name, email, password, role) VALUES (?, ?, ?, ?, ?) "
                           + "ON CONFLICT (id) DO UPDATE SET name=EXCLUDED.name, email=EXCLUDED.email, "
                           + "password=EXCLUDED.password, role=EXCLUDED.role";
            try (PreparedStatement ps = conn.prepareStatement(upsert)) {
                for (User user : users) {
                    ps.setInt(1, user.getId());
                    ps.setString(2, user.getName());
                    ps.setString(3, user.getEmail());
                    ps.setString(4, user.getPassword());
                    ps.setString(5, user.getRole());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            // Reset sequence
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("SELECT setval('users_id_seq', COALESCE((SELECT MAX(id) FROM users), 1))");
            }

            conn.commit();
            System.out.println("  [DB] Saved " + users.size() + " users to PostgreSQL");
        } catch (SQLException e) {
            System.out.println("  [DB Fallback] Saving users to file: " + e.getMessage());
            saveUsersToFile(users);
        }

        // Also keep txt file in sync as backup
        saveUsersToFile(users);
    }

    // ==================== BOOK OPERATIONS ====================
    public static ArrayList<Book> loadBooks() {
        ArrayList<Book> books = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                 "SELECT id, title, author, category, year, quantity, available FROM books ORDER BY id")) {

            while (rs.next()) {
                Book book = new Book(
                    rs.getInt("id"),
                    rs.getString("title"),
                    rs.getString("author"),
                    rs.getString("category"),
                    rs.getInt("year"),
                    rs.getInt("quantity"),
                    rs.getInt("available")
                );
                books.add(book);
            }
            System.out.println("  [DB] Loaded " + books.size() + " books from PostgreSQL");
        } catch (SQLException e) {
            System.out.println("  [DB Fallback] Loading books from file: " + e.getMessage());
            return loadBooksFromFile();
        }
        return books;
    }

    public static void saveBooks(ArrayList<Book> books) {
        try (Connection conn = DatabaseManager.getConnection()) {
            conn.setAutoCommit(false);

            // Upsert each book
            String upsert = "INSERT INTO books (id, title, author, category, year, quantity, available) "
                           + "VALUES (?, ?, ?, ?, ?, ?, ?) "
                           + "ON CONFLICT (id) DO UPDATE SET title=EXCLUDED.title, author=EXCLUDED.author, "
                           + "category=EXCLUDED.category, year=EXCLUDED.year, quantity=EXCLUDED.quantity, "
                           + "available=EXCLUDED.available";
            try (PreparedStatement ps = conn.prepareStatement(upsert)) {
                for (Book book : books) {
                    ps.setInt(1, book.getId());
                    ps.setString(2, book.getTitle());
                    ps.setString(3, book.getAuthor());
                    ps.setString(4, book.getCategory());
                    ps.setInt(5, book.getYear());
                    ps.setInt(6, book.getQuantity());
                    ps.setInt(7, book.getAvailable());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            // Delete books not in the list (handles book deletion)
            if (!books.isEmpty()) {
                StringBuilder ids = new StringBuilder();
                for (int i = 0; i < books.size(); i++) {
                    if (i > 0) ids.append(",");
                    ids.append(books.get(i).getId());
                }
                try (Statement stmt = conn.createStatement()) {
                    stmt.execute("DELETE FROM books WHERE id NOT IN (" + ids.toString() + ")");
                }
            }

            // Reset sequence
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("SELECT setval('books_id_seq', COALESCE((SELECT MAX(id) FROM books), 1))");
            }

            conn.commit();
            System.out.println("  [DB] Saved " + books.size() + " books to PostgreSQL");
        } catch (SQLException e) {
            System.out.println("  [DB Fallback] Saving books to file: " + e.getMessage());
            saveBooksToFile(books);
        }

        // Also keep txt file in sync as backup
        saveBooksToFile(books);
    }

    // ==================== BORROW RECORD OPERATIONS ====================
    public static ArrayList<BorrowRecord> loadBorrows() {
        ArrayList<BorrowRecord> records = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(
                 "SELECT user_id, book_id, borrow_date, status FROM borrow_records ORDER BY id")) {

            while (rs.next()) {
                BorrowRecord record = new BorrowRecord(
                    rs.getInt("user_id"),
                    rs.getInt("book_id"),
                    rs.getString("borrow_date"),
                    rs.getString("status")
                );
                records.add(record);
            }
            System.out.println("  [DB] Loaded " + records.size() + " borrow records from PostgreSQL");
        } catch (SQLException e) {
            System.out.println("  [DB Fallback] Loading borrows from file: " + e.getMessage());
            return loadBorrowsFromFile();
        }
        return records;
    }

    public static void saveBorrows(ArrayList<BorrowRecord> records) {
        try (Connection conn = DatabaseManager.getConnection()) {
            conn.setAutoCommit(false);

            // Clear and re-insert all records (matching original file behavior)
            try (Statement stmt = conn.createStatement()) {
                stmt.execute("DELETE FROM borrow_records");
            }

            String insert = "INSERT INTO borrow_records (user_id, book_id, borrow_date, status) VALUES (?, ?, ?, ?)";
            try (PreparedStatement ps = conn.prepareStatement(insert)) {
                for (BorrowRecord record : records) {
                    ps.setInt(1, record.getUserId());
                    ps.setInt(2, record.getBookId());
                    ps.setString(3, record.getBorrowDate());
                    ps.setString(4, record.getStatus());
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            conn.commit();
            System.out.println("  [DB] Saved " + records.size() + " borrow records to PostgreSQL");
        } catch (SQLException e) {
            System.out.println("  [DB Fallback] Saving borrows to file: " + e.getMessage());
            saveBorrowsToFile(records);
        }

        // Also keep txt file in sync as backup
        saveBorrowsToFile(records);
    }

    // ==================== REVIEWS OPERATIONS ====================
    public static ArrayList<String> loadReviews() {
        ArrayList<String> reviews = new ArrayList<>();
        try (Connection conn = DatabaseManager.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery("SELECT content FROM reviews ORDER BY id")) {

            while (rs.next()) {
                reviews.add(rs.getString("content"));
            }
            System.out.println("  [DB] Loaded " + reviews.size() + " reviews from PostgreSQL");
        } catch (SQLException e) {
            System.out.println("  [DB Fallback] Loading reviews from file: " + e.getMessage());
            return loadReviewsFromFile();
        }
        return reviews;
    }

    public static void saveReviews(ArrayList<String> reviews) {
        try (Connection conn = DatabaseManager.getConnection()) {
            conn.setAutoCommit(false);

            try (Statement stmt = conn.createStatement()) {
                stmt.execute("DELETE FROM reviews");
            }

            String insert = "INSERT INTO reviews (content) VALUES (?)";
            try (PreparedStatement ps = conn.prepareStatement(insert)) {
                for (String review : reviews) {
                    ps.setString(1, review);
                    ps.addBatch();
                }
                ps.executeBatch();
            }

            conn.commit();
            System.out.println("  [DB] Saved " + reviews.size() + " reviews to PostgreSQL");
        } catch (SQLException e) {
            System.out.println("  [DB Fallback] Saving reviews to file: " + e.getMessage());
            saveReviewsToFile(reviews);
        }

        // Also keep txt file in sync as backup
        saveReviewsToFile(reviews);
    }

    // ==================== REPORT GENERATION ====================
    public static void saveReport(String content) {
        // Reports are always saved to file (not stored in DB)
        try {
            File dir = new File("reports/");
            if (!dir.exists()) dir.mkdirs();

            BufferedWriter writer = new BufferedWriter(new FileWriter("reports/report.txt"));
            writer.write(content);
            writer.close();
            System.out.println("  Report saved to reports/report.txt");
        } catch (IOException e) {
            System.out.println("  [Error] Writing report: " + e.getMessage());
        }
    }

    // ==================== FILE FALLBACK METHODS ====================
    // These are used as backup when DB is unavailable

    private static ArrayList<User> loadUsersFromFile() {
        ArrayList<User> users = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_DIR + "users.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    User user = User.fromFileString(line);
                    if (user != null) users.add(user);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("  [Info] users.txt not found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("  [Error] Reading users.txt: " + e.getMessage());
        }
        return users;
    }

    private static void saveUsersToFile(ArrayList<User> users) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_DIR + "users.txt"))) {
            for (User user : users) {
                writer.write(user.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("  [Error] Writing users.txt: " + e.getMessage());
        }
    }

    private static ArrayList<Book> loadBooksFromFile() {
        ArrayList<Book> books = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_DIR + "books.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    Book book = Book.fromFileString(line);
                    if (book != null) books.add(book);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("  [Info] books.txt not found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("  [Error] Reading books.txt: " + e.getMessage());
        }
        return books;
    }

    private static void saveBooksToFile(ArrayList<Book> books) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_DIR + "books.txt"))) {
            for (Book book : books) {
                writer.write(book.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("  [Error] Writing books.txt: " + e.getMessage());
        }
    }

    private static ArrayList<BorrowRecord> loadBorrowsFromFile() {
        ArrayList<BorrowRecord> records = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_DIR + "borrow.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) {
                    BorrowRecord record = BorrowRecord.fromFileString(line);
                    if (record != null) records.add(record);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("  [Info] borrow.txt not found. Starting fresh.");
        } catch (IOException e) {
            System.out.println("  [Error] Reading borrow.txt: " + e.getMessage());
        }
        return records;
    }

    private static void saveBorrowsToFile(ArrayList<BorrowRecord> records) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_DIR + "borrow.txt"))) {
            for (BorrowRecord record : records) {
                writer.write(record.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("  [Error] Writing borrow.txt: " + e.getMessage());
        }
    }

    private static ArrayList<String> loadReviewsFromFile() {
        ArrayList<String> reviews = new ArrayList<>();
        try (BufferedReader reader = new BufferedReader(new FileReader(DATA_DIR + "reviews.txt"))) {
            String line;
            while ((line = reader.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) reviews.add(line);
            }
        } catch (FileNotFoundException e) {
            // reviews file is optional
        } catch (IOException e) {
            System.out.println("  [Error] Reading reviews.txt: " + e.getMessage());
        }
        return reviews;
    }

    private static void saveReviewsToFile(ArrayList<String> reviews) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(DATA_DIR + "reviews.txt"))) {
            for (String review : reviews) {
                writer.write(review);
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("  [Error] Writing reviews.txt: " + e.getMessage());
        }
    }
}
