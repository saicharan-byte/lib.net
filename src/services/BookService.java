package services;

import models.Book;
import dsa.BST;
import filehandling.FileHandler;

import java.util.ArrayList;

public class BookService {

    private BST bookTree;

    public BookService() {
        bookTree = new BST();
        loadBooksFromFile();
    }

    // ADD BOOK
    public void addBook(int id, String title, String author, String category, int year, int quantity) {
        if (bookTree.search(id) != null) {
            System.out.println("[Error] Book ID " + id + " already exists!");
            return;
        }
        Book book = new Book(id, title, author, category, year, quantity, quantity);
        bookTree.insert(book);
        saveBooksToFile();
        System.out.println("Book added successfully: " + title);
    }

    // DELETE BOOK
    public void deleteBook(int id) {
        Book book = bookTree.search(id);
        if (book == null) {
            System.out.println("[Error] Book ID " + id + " not found!");
            return;
        }
        bookTree.delete(id);
        saveBooksToFile();
        System.out.println("Book deleted: " + book.getTitle());
    }

    // SEARCH BOOK
    public Book searchBook(int id) {
        Book book = bookTree.search(id);
        if (book == null) {
            System.out.println("Book not found with ID: " + id);
        }
        return book;
    }

    // UPDATE BOOK
    public void updateBook(int id, String title, String author, String category, int year, int quantity) {
        Book book = bookTree.search(id);
        if (book == null) {
            System.out.println("[Error] Book ID " + id + " not found!");
            return;
        }
        book.setTitle(title);
        book.setAuthor(author);
        book.setCategory(category);
        book.setYear(year);
        book.setQuantity(quantity);
        saveBooksToFile();
        System.out.println("Book updated successfully!");
    }

    // DISPLAY ALL BOOKS
    public void displayAllBooks() {
        ArrayList<Book> books = bookTree.inorder();
        if (books.isEmpty()) {
            System.out.println("No books in library.");
            return;
        }

        System.out.println("\n--- All Books ---");
        System.out.printf("%-6s %-22s %-18s %-14s %-6s %-5s %-7s%n",
            "ID", "Title", "Author", "Category", "Year", "Qty", "Avail");
        System.out.println("----------------------------------------------------------------------------------------------");
        for (Book b : books) {
            System.out.printf("%-6d %-22s %-18s %-14s %-6d %-5d %-7d%n",
                b.getId(), b.getTitle(), b.getAuthor(), b.getCategory(), b.getYear(), b.getQuantity(), b.getAvailable());
        }
    }

    // TREE VISUALIZATION
    public void displayTree() {
        bookTree.printTree();
    }

    // FILE OPERATIONS
    public void saveBooksToFile() {
        FileHandler.saveBooks(bookTree.inorder());
    }

    public void loadBooksFromFile() {
        ArrayList<Book> books = FileHandler.loadBooks();
        for (Book book : books) {
            bookTree.insert(book);
        }
    }

    // UTILITY
    public ArrayList<Book> getAllBooks() {
        return bookTree.inorder();
    }

    public BST getBookTree() {
        return bookTree;
    }
}
