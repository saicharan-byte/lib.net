package services;

import dsa.GreedyDP;
import java.util.ArrayList;

public class GreedyDPService {

    // READING SCHEDULE (Activity Selection)
    public void getReadingSchedule() {
        // Sample reading activities [startHour, endHour]
        int[][] activities = {
            {1, 3},   // Read Java Basics
            {2, 5},   // Read DSA Guide
            {4, 7},   // Read Spring Boot
            {1, 4},   // Read Python Crash Course
            {5, 8},   // Read Algorithm Design
            {3, 6},   // Read OOP Concepts
            {6, 9},   // Read Collections Framework
            {8, 10}   // Read JDBC Handbook
        };

        String[] bookNames = {
            "Java Basics", "DSA Guide", "Spring Boot", "Python Crash Course",
            "Algorithm Design", "OOP Concepts", "Collections Framework", "JDBC Handbook"
        };

        System.out.println("\n=== Optimal Reading Schedule (Greedy: Activity Selection) ===");
        System.out.println("Available reading slots:");
        for (int i = 0; i < activities.length; i++) {
            System.out.println("  " + bookNames[i] + " : " + activities[i][0] + ":00 - " + activities[i][1] + ":00");
        }

        ArrayList<int[]> selected = GreedyDP.activitySelection(activities);

        System.out.println("\nOptimal non-overlapping schedule:");
        for (int[] act : selected) {
            // Find matching book name
            for (int i = 0; i < activities.length; i++) {
                if (activities[i][0] == act[0] && activities[i][1] == act[1]) {
                    System.out.println("  " + act[0] + ":00 - " + act[1] + ":00 -> " + bookNames[i]);
                    break;
                }
            }
        }
        System.out.println("Total books to read: " + selected.size());
    }

    // STORAGE OPTIMIZATION (0/1 Knapsack)
    public void optimizeStorage() {
        // Sample: books with [importance value, pages as weight]
        String[] books = {"Java Basics", "DSA Guide", "Spring Boot", "Algorithm Design", "JDBC Handbook"};
        int[] values = {10, 8, 7, 9, 6};  // importance
        int[] weights = {300, 250, 400, 350, 200}; // pages
        int capacity = 800; // max pages you can read

        System.out.println("\n=== Storage Optimization (DP: 0/1 Knapsack) ===");
        System.out.println("Reading capacity: " + capacity + " pages");
        System.out.println("Available books:");
        for (int i = 0; i < books.length; i++) {
            System.out.println("  " + books[i] + " - Value: " + values[i] + ", Pages: " + weights[i]);
        }

        int[][] result = GreedyDP.knapsack01(values, weights, capacity);
        int maxValue = result[0][0];

        System.out.println("\nOptimal selection (Max value = " + maxValue + "):");
        int totalPages = 0;
        for (int idx : result[1]) {
            System.out.println("  * " + books[idx] + " (Value: " + values[idx] + ", Pages: " + weights[idx] + ")");
            totalPages += weights[idx];
        }
        System.out.println("Total pages: " + totalPages + "/" + capacity);
    }

    // READING TREND (LIS)
    public void trackReadingTrend() {
        // Monthly reading counts
        int[] readings = {2, 1, 4, 3, 5, 7, 6, 8, 10};
        String[] months = {"Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep"};

        System.out.println("\n=== Reading Trend Analysis (DP: Longest Increasing Subsequence) ===");
        System.out.println("Monthly books read:");
        for (int i = 0; i < readings.length; i++) {
            StringBuilder bar = new StringBuilder();
            for (int j = 0; j < readings[i]; j++) bar.append("#");
            System.out.println("  " + months[i] + ": " + readings[i] + " books  " + bar);
        }

        int lisLength = GreedyDP.longestIncreasingSubsequence(readings);
        ArrayList<Integer> lisSeq = GreedyDP.lisSequence(readings);

        System.out.println("\nLongest increasing reading trend: " + lisLength + " months");
        System.out.print("  Trend: ");
        for (int i = 0; i < lisSeq.size(); i++) {
            System.out.print(lisSeq.get(i) + " books");
            if (i < lisSeq.size() - 1) System.out.print(" -> ");
        }
        System.out.println();
        System.out.println("Reading improvement detected!");
    }
}
