package dsa;

import java.util.LinkedList;

public class WaitingQueue {

    private LinkedList<int[]> queue; // each element: [userId, bookId]

    public WaitingQueue() {
        queue = new LinkedList<>();
    }

    public void enqueue(int userId, int bookId) {
        queue.addLast(new int[]{userId, bookId});
    }

    public int[] dequeue() {
        if (queue.isEmpty()) return null;
        return queue.removeFirst();
    }

    public int[] peek() {
        if (queue.isEmpty()) return null;
        return queue.peekFirst();
    }

    public boolean isEmpty() {
        return queue.isEmpty();
    }

    public int size() {
        return queue.size();
    }

    public void display() {
        if (queue.isEmpty()) {
            System.out.println("  Waiting queue is empty.");
            return;
        }
        System.out.println("  === Waiting Queue ===");
        int pos = 1;
        for (int[] entry : queue) {
            System.out.println("  " + pos + ". User ID: " + entry[0] + " | Book ID: " + entry[1]);
            pos++;
        }
    }

    // Check if a user is already waiting for a specific book
    public boolean isWaiting(int userId, int bookId) {
        for (int[] entry : queue) {
            if (entry[0] == userId && entry[1] == bookId)
                return true;
        }
        return false;
    }
}
