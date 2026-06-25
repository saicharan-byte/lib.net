package services;

import dsa.Graph;
import java.util.ArrayList;

public class GraphService {

    private Graph graph;

    public GraphService() {
        graph = new Graph();
        buildDefaultGraph();
    }

    // ==================== BUILD DEFAULT KNOWLEDGE GRAPH ====================
    private void buildDefaultGraph() {
        // Unweighted edges (for BFS/DFS - related books)
        graph.addEdge("Java Basics", "OOP Concepts");
        graph.addEdge("Java Basics", "DSA Guide");
        graph.addEdge("Java Basics", "Spring Boot");
        graph.addEdge("Java Basics", "JDBC Handbook");
        graph.addEdge("DSA Guide", "Algorithm Design");
        graph.addEdge("DSA Guide", "Collections Framework");
        graph.addEdge("OOP Concepts", "Collections Framework");
        graph.addEdge("Spring Boot", "JDBC Handbook");
        graph.addEdge("Python Crash Course", "Algorithm Design");

        // Weighted edges (for Dijkstra - learning paths)
        graph.addWeightedEdge("Java Basics", "OOP Concepts", 2);
        graph.addWeightedEdge("OOP Concepts", "Collections Framework", 1);
        graph.addWeightedEdge("Collections Framework", "Spring Boot", 3);
        graph.addWeightedEdge("Java Basics", "DSA Guide", 3);
        graph.addWeightedEdge("DSA Guide", "Algorithm Design", 2);
        graph.addWeightedEdge("Spring Boot", "JDBC Handbook", 2);
        graph.addWeightedEdge("Java Basics", "JDBC Handbook", 4);
        graph.addWeightedEdge("Python Crash Course", "Algorithm Design", 3);
    }

    // ==================== RELATED BOOKS (BFS) ====================
    public void getRelatedBooks(String bookTitle) {
        ArrayList<String> related = graph.bfs(bookTitle);

        if (related.isEmpty()) {
            System.out.println("  [Info] No connections found for: " + bookTitle);
            return;
        }

        System.out.println("\n  === Books Related to \"" + bookTitle + "\" (BFS) ===");
        for (int i = 1; i < related.size(); i++) { // skip first (itself)
            System.out.println("  " + i + ". " + related.get(i));
        }
    }

    // ==================== DEEP EXPLORATION (DFS) ====================
    public void exploreTopics(String bookTitle) {
        ArrayList<String> explored = graph.dfs(bookTitle);

        if (explored.isEmpty()) {
            System.out.println("  [Info] No connections found for: " + bookTitle);
            return;
        }

        System.out.println("\n  === Deep Topic Exploration from \"" + bookTitle + "\" (DFS) ===");
        for (int i = 0; i < explored.size(); i++) {
            StringBuilder indent = new StringBuilder();
            for (int j = 0; j < i; j++) indent.append("  ");
            System.out.println("  " + indent + "-> " + explored.get(i));
        }
    }

    // ==================== SHORTEST LEARNING PATH (Dijkstra) ====================
    public void findLearningPath(String source) {
        graph.dijkstra(source);
    }

    // ==================== DISPLAY GRAPH ====================
    public void displayGraph() {
        graph.displayGraph();
    }

    public boolean hasBook(String title) {
        return graph.hasNode(title);
    }
}
