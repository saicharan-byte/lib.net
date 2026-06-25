package ui;

import models.User;
import models.Book;
import services.*;

import java.util.ArrayList;
import java.util.Scanner;

public class ConsoleUI {

    private Scanner scanner;
    private UserService userService;
    private BookService bookService;
    private SearchService searchService;
    private BorrowService borrowService;
    private AnalyticsService analyticsService;
    private GraphService graphService;
    private SortingService sortingService;
    private GreedyDPService greedyDPService;
    private AdminService adminService;

    private User currentUser;

    public ConsoleUI() {
        scanner = new Scanner(System.in);
        userService = new UserService();
        bookService = new BookService();
        searchService = new SearchService();
        borrowService = new BorrowService();
        analyticsService = new AnalyticsService();
        graphService = new GraphService();
        sortingService = new SortingService();
        greedyDPService = new GreedyDPService();
        adminService = new AdminService();

        // Build search index
        searchService.buildIndex(bookService.getAllBooks());
    }

    public void start() {
        System.out.println("\n===== LibraryNet - Library Management System =====");
        System.out.println("DSA: AVL | BST | Trie | Heap | Graph");
        System.out.println("Algorithms: Dijkstra | Sort | DP\n");

        while (true) {
            if (currentUser == null) {
                showLoginMenu();
            } else if (currentUser.getRole().equalsIgnoreCase("admin")) {
                showAdminMenu();
            } else {
                showStudentMenu();
            }
        }
    }

    // LOGIN MENU
    private void showLoginMenu() {
        System.out.println("\n--- LOGIN / REGISTER ---");
        System.out.println("1. Login");
        System.out.println("2. Register");
        System.out.println("0. Exit");
        System.out.print("Enter choice: ");

        int choice = readInt();
        switch (choice) {
            case 1: handleLogin(); break;
            case 2: handleRegister(); break;
            case 0:
                System.out.println("Thank you for using LibraryNet! Goodbye.");
                System.exit(0);
            default: System.out.println("Invalid choice!");
        }
    }

    private void handleLogin() {
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        currentUser = userService.loginUser(email, password);
    }

    private void handleRegister() {
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();
        System.out.print("Email: ");
        String email = scanner.nextLine().trim();
        System.out.print("Password: ");
        String password = scanner.nextLine().trim();
        System.out.print("Role (student/admin): ");
        String role = scanner.nextLine().trim();
        userService.registerUser(name, email, password, role);
    }

    // STUDENT MENU
    private void showStudentMenu() {
        System.out.println("\n--- STUDENT DASHBOARD ---");
        System.out.println("Welcome, " + currentUser.getName());
        System.out.println("1.  View All Books");
        System.out.println("2.  Search Book (Auto-Complete)");
        System.out.println("3.  Borrow Book");
        System.out.println("4.  Return Book");
        System.out.println("5.  My Borrow History");
        System.out.println("6.  Knowledge Graph (Related Books)");
        System.out.println("7.  Learning Path (Dijkstra)");
        System.out.println("8.  Sort Books");
        System.out.println("9.  Reading Schedule (Greedy)");
        System.out.println("10. Reading Trend (LIS)");
        System.out.println("0.  Logout");
        System.out.print("Enter choice: ");

        int choice = readInt();
        switch (choice) {
            case 1: bookService.displayAllBooks(); break;
            case 2: handleSearch(); break;
            case 3: handleBorrow(); break;
            case 4: handleReturn(); break;
            case 5: borrowService.displayBorrowHistory(currentUser.getId()); break;
            case 6: handleKnowledgeGraph(); break;
            case 7: handleLearningPath(); break;
            case 8: handleSorting(); break;
            case 9: greedyDPService.getReadingSchedule(); break;
            case 10: greedyDPService.trackReadingTrend(); break;
            case 0:
                System.out.println("Logged out.");
                currentUser = null;
                break;
            default: System.out.println("Invalid choice!");
        }
    }

    // ADMIN MENU
    private void showAdminMenu() {
        System.out.println("\n--- ADMIN DASHBOARD ---");
        System.out.println("Welcome, " + currentUser.getName());
        System.out.println("1.  Add Book");
        System.out.println("2.  Delete Book");
        System.out.println("3.  Update Book");
        System.out.println("4.  View All Books");
        System.out.println("5.  View BST Visualization");
        System.out.println("6.  Search Book (Auto-Complete)");
        System.out.println("7.  View All Users");
        System.out.println("8.  View All Borrows");
        System.out.println("9.  View Waiting Queue");
        System.out.println("10. Analytics - Most Borrowed");
        System.out.println("11. Analytics - Popular Category");
        System.out.println("12. Analytics - User Activity");
        System.out.println("13. Analytics - Chart");
        System.out.println("14. Analytics - Monthly Stats");
        System.out.println("15. Knowledge Graph");
        System.out.println("16. Learning Path (Dijkstra)");
        System.out.println("17. Sort Books");
        System.out.println("18. Reading Schedule (Greedy)");
        System.out.println("19. Storage Optimization (Knapsack)");
        System.out.println("20. Reading Trend (LIS)");
        System.out.println("21. Generate Report");
        System.out.println("0.  Logout");
        System.out.print("Enter choice: ");

        int choice = readInt();
        switch (choice) {
            case 1: handleAddBook(); break;
            case 2: handleDeleteBook(); break;
            case 3: handleUpdateBook(); break;
            case 4: bookService.displayAllBooks(); break;
            case 5: bookService.displayTree(); break;
            case 6: handleSearch(); break;
            case 7: userService.displayAllUsers(); break;
            case 8: borrowService.displayAllBorrows(); break;
            case 9: borrowService.displayWaitingQueue(); break;
            case 10:
                analyticsService.mostBorrowedBooks(borrowService.getAllRecords(), bookService.getAllBooks());
                break;
            case 11:
                analyticsService.popularCategory(borrowService.getAllRecords(), bookService.getAllBooks());
                break;
            case 12:
                analyticsService.userActivity(borrowService.getAllRecords());
                break;
            case 13:
                analyticsService.printAsciiChart(borrowService.getAllRecords(), bookService.getAllBooks());
                break;
            case 14:
                analyticsService.monthlyStatistics(borrowService.getAllRecords());
                break;
            case 15: handleKnowledgeGraph(); break;
            case 16: handleLearningPath(); break;
            case 17: handleSorting(); break;
            case 18: greedyDPService.getReadingSchedule(); break;
            case 19: greedyDPService.optimizeStorage(); break;
            case 20: greedyDPService.trackReadingTrend(); break;
            case 21:
                adminService.generateReport(bookService.getAllBooks(), borrowService.getAllRecords(), userService.getAllUsers());
                break;
            case 0:
                System.out.println("Logged out.");
                currentUser = null;
                break;
            default: System.out.println("Invalid choice!");
        }
    }

    // HANDLERS
    private void handleAddBook() {
        System.out.print("Book ID: ");
        int id = readInt();
        System.out.print("Title: ");
        String title = scanner.nextLine().trim();
        System.out.print("Author: ");
        String author = scanner.nextLine().trim();
        System.out.print("Category: ");
        String category = scanner.nextLine().trim();
        System.out.print("Year: ");
        int year = readInt();
        System.out.print("Quantity: ");
        int quantity = readInt();

        bookService.addBook(id, title, author, category, year, quantity);
        searchService.buildIndex(bookService.getAllBooks()); // rebuild index
    }

    private void handleDeleteBook() {
        System.out.print("Enter Book ID to delete: ");
        int id = readInt();
        bookService.deleteBook(id);
        searchService.buildIndex(bookService.getAllBooks());
    }

    private void handleUpdateBook() {
        System.out.print("Enter Book ID to update: ");
        int id = readInt();
        Book book = bookService.searchBook(id);
        if (book == null) return;

        System.out.println("Current: " + book);
        System.out.print("New Title (or press Enter to keep): ");
        String title = scanner.nextLine().trim();
        if (title.isEmpty()) title = book.getTitle();
        System.out.print("New Author (or press Enter to keep): ");
        String author = scanner.nextLine().trim();
        if (author.isEmpty()) author = book.getAuthor();
        System.out.print("New Category (or press Enter to keep): ");
        String category = scanner.nextLine().trim();
        if (category.isEmpty()) category = book.getCategory();
        System.out.print("New Year (or 0 to keep): ");
        int year = readInt();
        if (year == 0) year = book.getYear();
        System.out.print("New Quantity (or 0 to keep): ");
        int quantity = readInt();
        if (quantity == 0) quantity = book.getQuantity();

        bookService.updateBook(id, title, author, category, year, quantity);
        searchService.buildIndex(bookService.getAllBooks());
    }

    private void handleSearch() {
        System.out.println("\nSearch by:");
        System.out.println("1. Title");
        System.out.println("2. Author");
        System.out.println("3. Category");
        System.out.print("Choice: ");
        int choice = readInt();

        String type;
        switch (choice) {
            case 1: type = "title"; break;
            case 2: type = "author"; break;
            case 3: type = "category"; break;
            default:
                System.out.println("Invalid choice!");
                return;
        }

        System.out.print("Enter search prefix: ");
        String prefix = scanner.nextLine().trim();
        searchService.displaySuggestions(prefix, type);
    }

    private void handleBorrow() {
        System.out.print("Enter Book ID to borrow: ");
        int bookId = readInt();
        borrowService.borrowBook(currentUser.getId(), bookId, bookService);
    }

    private void handleReturn() {
        System.out.print("Enter Book ID to return: ");
        int bookId = readInt();
        borrowService.returnBook(currentUser.getId(), bookId, bookService);
    }

    private void handleKnowledgeGraph() {
        System.out.println("\nKnowledge Graph Options:");
        System.out.println("1. View full graph");
        System.out.println("2. Related books (BFS)");
        System.out.println("3. Deep exploration (DFS)");
        System.out.print("Choice: ");
        int choice = readInt();

        switch (choice) {
            case 1:
                graphService.displayGraph();
                break;
            case 2:
                System.out.print("Enter book title: ");
                String title = scanner.nextLine().trim();
                graphService.getRelatedBooks(title);
                break;
            case 3:
                System.out.print("Enter book title: ");
                String title2 = scanner.nextLine().trim();
                graphService.exploreTopics(title2);
                break;
            default:
                System.out.println("Invalid choice!");
        }
    }

    private void handleLearningPath() {
        System.out.print("Enter starting book title: ");
        String source = scanner.nextLine().trim();
        graphService.findLearningPath(source);
    }

    private void handleSorting() {
        System.out.println("\nSort books by:");
        System.out.println("1. Title (Merge Sort)");
        System.out.println("2. Year (Quick Sort)");
        System.out.println("3. Popularity (Heap Sort)");
        System.out.println("4. Book ID (Radix Sort)");
        System.out.print("Choice: ");
        int choice = readInt();

        ArrayList<Book> books = bookService.getAllBooks();
        if (books.isEmpty()) {
            System.out.println("No books to sort.");
            return;
        }

        switch (choice) {
            case 1: sortingService.sortByTitle(books); break;
            case 2: sortingService.sortByYear(books); break;
            case 3: sortingService.sortByPopularity(books); break;
            case 4: sortingService.sortById(books); break;
            default: System.out.println("Invalid choice!");
        }
    }

    // UTILITY
    private int readInt() {
        try {
            String line = scanner.nextLine().trim();
            return Integer.parseInt(line);
        } catch (NumberFormatException e) {
            return -1;
        }
    }
}
