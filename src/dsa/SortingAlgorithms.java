package dsa;

import models.Book;
import java.util.ArrayList;

public class SortingAlgorithms {

    // ==================== MERGE SORT (by title) ====================
    public static ArrayList<Book> mergeSort(ArrayList<Book> books, String sortBy) {
        if (books.size() <= 1) return books;

        int mid = books.size() / 2;
        ArrayList<Book> left = new ArrayList<>(books.subList(0, mid));
        ArrayList<Book> right = new ArrayList<>(books.subList(mid, books.size()));

        left = mergeSort(left, sortBy);
        right = mergeSort(right, sortBy);

        return merge(left, right, sortBy);
    }

    private static ArrayList<Book> merge(ArrayList<Book> left, ArrayList<Book> right, String sortBy) {
        ArrayList<Book> result = new ArrayList<>();
        int i = 0, j = 0;

        while (i < left.size() && j < right.size()) {
            boolean takeLeft;
            switch (sortBy) {
                case "title":
                    takeLeft = left.get(i).getTitle().compareToIgnoreCase(right.get(j).getTitle()) <= 0;
                    break;
                case "year":
                    takeLeft = left.get(i).getYear() <= right.get(j).getYear();
                    break;
                default:
                    takeLeft = left.get(i).getId() <= right.get(j).getId();
            }
            if (takeLeft)
                result.add(left.get(i++));
            else
                result.add(right.get(j++));
        }

        while (i < left.size()) result.add(left.get(i++));
        while (j < right.size()) result.add(right.get(j++));

        return result;
    }

    // ==================== QUICK SORT (by year) ====================
    public static void quickSort(ArrayList<Book> books, int low, int high, String sortBy) {
        if (low < high) {
            int pi = partition(books, low, high, sortBy);
            quickSort(books, low, pi - 1, sortBy);
            quickSort(books, pi + 1, high, sortBy);
        }
    }

    private static int partition(ArrayList<Book> books, int low, int high, String sortBy) {
        Book pivot = books.get(high);
        int i = low - 1;

        for (int j = low; j < high; j++) {
            boolean swap;
            switch (sortBy) {
                case "title":
                    swap = books.get(j).getTitle().compareToIgnoreCase(pivot.getTitle()) < 0;
                    break;
                case "year":
                    swap = books.get(j).getYear() < pivot.getYear();
                    break;
                default:
                    swap = books.get(j).getId() < pivot.getId();
            }
            if (swap) {
                i++;
                Book temp = books.get(i);
                books.set(i, books.get(j));
                books.set(j, temp);
            }
        }
        Book temp = books.get(i + 1);
        books.set(i + 1, books.get(high));
        books.set(high, temp);
        return i + 1;
    }

    // ==================== HEAP SORT (by popularity/available desc) ====================
    public static void heapSort(ArrayList<Book> books) {
        int n = books.size();

        // Build max heap based on (quantity - available) which indicates borrow count
        for (int i = n / 2 - 1; i >= 0; i--)
            heapify(books, n, i);

        for (int i = n - 1; i > 0; i--) {
            Book temp = books.get(0);
            books.set(0, books.get(i));
            books.set(i, temp);
            heapify(books, i, 0);
        }
    }

    private static void heapify(ArrayList<Book> books, int n, int i) {
        int largest = i;
        int left = 2 * i + 1;
        int right = 2 * i + 2;

        int popI = books.get(largest).getQuantity() - books.get(largest).getAvailable();
        if (left < n) {
            int popL = books.get(left).getQuantity() - books.get(left).getAvailable();
            if (popL > popI) largest = left;
        }
        if (right < n) {
            int popI2 = books.get(largest).getQuantity() - books.get(largest).getAvailable();
            int popR = books.get(right).getQuantity() - books.get(right).getAvailable();
            if (popR > popI2) largest = right;
        }

        if (largest != i) {
            Book swap = books.get(i);
            books.set(i, books.get(largest));
            books.set(largest, swap);
            heapify(books, n, largest);
        }
    }

    // ==================== RADIX SORT (by book ID) ====================
    public static void radixSort(ArrayList<Book> books) {
        if (books.isEmpty()) return;

        int max = books.get(0).getId();
        for (Book b : books)
            if (b.getId() > max) max = b.getId();

        for (int exp = 1; max / exp > 0; exp *= 10)
            countSort(books, exp);
    }

    private static void countSort(ArrayList<Book> books, int exp) {
        int n = books.size();
        Book[] output = new Book[n];
        int[] count = new int[10];

        for (int i = 0; i < n; i++)
            count[(books.get(i).getId() / exp) % 10]++;

        for (int i = 1; i < 10; i++)
            count[i] += count[i - 1];

        for (int i = n - 1; i >= 0; i--) {
            int digit = (books.get(i).getId() / exp) % 10;
            output[count[digit] - 1] = books.get(i);
            count[digit]--;
        }

        for (int i = 0; i < n; i++)
            books.set(i, output[i]);
    }
}
