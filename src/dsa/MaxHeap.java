package dsa;

import java.util.ArrayList;

public class MaxHeap {

    private ArrayList<int[]> heap; // each element: [bookId, borrowCount]

    public MaxHeap() {
        heap = new ArrayList<>();
    }

    public void insert(int bookId, int borrowCount) {
        heap.add(new int[]{bookId, borrowCount});
        heapifyUp(heap.size() - 1);
    }

    private void heapifyUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (heap.get(index)[1] > heap.get(parent)[1]) {
                swap(index, parent);
                index = parent;
            } else break;
        }
    }

    public int[] extractMax() {
        if (heap.isEmpty()) return null;
        int[] max = heap.get(0);
        int last = heap.size() - 1;
        heap.set(0, heap.get(last));
        heap.remove(last);
        if (!heap.isEmpty()) heapify(0);
        return max;
    }

    public void heapify(int index) {
        int size = heap.size();
        int largest = index;
        int left = 2 * index + 1;
        int right = 2 * index + 2;

        if (left < size && heap.get(left)[1] > heap.get(largest)[1])
            largest = left;
        if (right < size && heap.get(right)[1] > heap.get(largest)[1])
            largest = right;

        if (largest != index) {
            swap(index, largest);
            heapify(largest);
        }
    }

    private void swap(int i, int j) {
        int[] temp = heap.get(i);
        heap.set(i, heap.get(j));
        heap.set(j, temp);
    }

    public boolean isEmpty() {
        return heap.isEmpty();
    }

    public int size() {
        return heap.size();
    }
}
