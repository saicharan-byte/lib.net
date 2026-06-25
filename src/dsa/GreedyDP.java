package dsa;

import java.util.ArrayList;
import java.util.Arrays;

public class GreedyDP {

    // ==================== ACTIVITY SELECTION (Greedy) ====================
    // Given activities with start and end times, select maximum non-overlapping
    public static ArrayList<int[]> activitySelection(int[][] activities) {
        // Sort by end time
        Arrays.sort(activities, (a, b) -> a[1] - b[1]);

        ArrayList<int[]> selected = new ArrayList<>();
        selected.add(activities[0]);
        int lastEnd = activities[0][1];

        for (int i = 1; i < activities.length; i++) {
            if (activities[i][0] >= lastEnd) {
                selected.add(activities[i]);
                lastEnd = activities[i][1];
            }
        }
        return selected;
    }

    // ==================== 0/1 KNAPSACK (DP) ====================
    // Select books (with page counts as weight) within a reading limit
    public static int[][] knapsack01(int[] values, int[] weights, int capacity) {
        int n = values.length;
        int[][] dp = new int[n + 1][capacity + 1];

        for (int i = 1; i <= n; i++) {
            for (int w = 0; w <= capacity; w++) {
                if (weights[i - 1] <= w)
                    dp[i][w] = Math.max(dp[i - 1][w], dp[i - 1][w - weights[i - 1]] + values[i - 1]);
                else
                    dp[i][w] = dp[i - 1][w];
            }
        }

        // Backtrack to find selected items
        ArrayList<Integer> selectedItems = new ArrayList<>();
        int w = capacity;
        for (int i = n; i > 0; i--) {
            if (dp[i][w] != dp[i - 1][w]) {
                selectedItems.add(i - 1);
                w -= weights[i - 1];
            }
        }

        // Return: first row = dp values, we'll use max value and selected indices
        int[][] result = new int[2][];
        result[0] = new int[]{dp[n][capacity]}; // max value
        result[1] = new int[selectedItems.size()];
        for (int i = 0; i < selectedItems.size(); i++)
            result[1][i] = selectedItems.get(i);

        return result;
    }

    // ==================== LIS — Longest Increasing Subsequence ====================
    // Track reading improvement trend
    public static int longestIncreasingSubsequence(int[] readings) {
        if (readings.length == 0) return 0;

        int n = readings.length;
        int[] dp = new int[n];
        Arrays.fill(dp, 1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (readings[j] < readings[i])
                    dp[i] = Math.max(dp[i], dp[j] + 1);
            }
        }

        int max = 0;
        for (int val : dp)
            max = Math.max(max, val);
        return max;
    }

    // Get the actual LIS sequence
    public static ArrayList<Integer> lisSequence(int[] readings) {
        if (readings.length == 0) return new ArrayList<>();

        int n = readings.length;
        int[] dp = new int[n];
        int[] parent = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(parent, -1);

        int maxLen = 1, maxIdx = 0;

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (readings[j] < readings[i] && dp[j] + 1 > dp[i]) {
                    dp[i] = dp[j] + 1;
                    parent[i] = j;
                }
            }
            if (dp[i] > maxLen) {
                maxLen = dp[i];
                maxIdx = i;
            }
        }

        ArrayList<Integer> sequence = new ArrayList<>();
        int idx = maxIdx;
        while (idx != -1) {
            sequence.add(0, readings[idx]);
            idx = parent[idx];
        }
        return sequence;
    }
}
