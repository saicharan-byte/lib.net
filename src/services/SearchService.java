package services;

import models.Book;
import dsa.Trie;

import java.util.ArrayList;

public class SearchService {

    private Trie titleTrie;
    private Trie authorTrie;
    private Trie categoryTrie;

    public SearchService() {
        titleTrie = new Trie();
        authorTrie = new Trie();
        categoryTrie = new Trie();
    }

    // Build tries from book list
    public void buildIndex(ArrayList<Book> books) {
        titleTrie = new Trie();
        authorTrie = new Trie();
        categoryTrie = new Trie();

        for (Book book : books) {
            titleTrie.insertWord(book.getTitle());
            authorTrie.insertWord(book.getAuthor());
            categoryTrie.insertWord(book.getCategory());
        }
    }

    // ==================== SEARCH BY TITLE ====================
    public ArrayList<String> searchByTitle(String prefix) {
        return titleTrie.suggestions(prefix);
    }

    // ==================== SEARCH BY AUTHOR ====================
    public ArrayList<String> searchByAuthor(String prefix) {
        return authorTrie.suggestions(prefix);
    }

    // ==================== SEARCH BY CATEGORY ====================
    public ArrayList<String> searchByCategory(String prefix) {
        return categoryTrie.suggestions(prefix);
    }

    // ==================== AUTO-SUGGEST DISPLAY ====================
    public void displaySuggestions(String prefix, String type) {
        ArrayList<String> results;

        switch (type.toLowerCase()) {
            case "title":
                results = searchByTitle(prefix);
                break;
            case "author":
                results = searchByAuthor(prefix);
                break;
            case "category":
                results = searchByCategory(prefix);
                break;
            default:
                System.out.println("  Invalid search type!");
                return;
        }

        if (results.isEmpty()) {
            System.out.println("  No suggestions found for \"" + prefix + "\"");
            return;
        }

        System.out.println("\n  === Auto-Suggestions for \"" + prefix + "\" (" + type + ") ===");
        for (int i = 0; i < results.size(); i++) {
            System.out.println("  " + (i + 1) + ". " + results.get(i));
        }
    }
}
