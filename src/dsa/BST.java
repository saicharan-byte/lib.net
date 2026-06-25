package dsa;

import models.Book;
import java.util.ArrayList;

public class BST {

    class Node {
        Book book;
        Node left, right;

        Node(Book book) {
            this.book = book;
        }
    }

    private Node root;

    // ==================== INSERT ====================
    public void insert(Book book) {
        root = insert(root, book);
    }

    private Node insert(Node node, Book book) {
        if (node == null) return new Node(book);
        if (book.getId() < node.book.getId())
            node.left = insert(node.left, book);
        else if (book.getId() > node.book.getId())
            node.right = insert(node.right, book);
        return node;
    }

    // ==================== SEARCH ====================
    public Book search(int id) {
        return search(root, id);
    }

    private Book search(Node node, int id) {
        if (node == null) return null;
        if (id == node.book.getId()) return node.book;
        if (id < node.book.getId()) return search(node.left, id);
        return search(node.right, id);
    }

    // ==================== DELETE ====================
    public void delete(int id) {
        root = delete(root, id);
    }

    private Node delete(Node node, int id) {
        if (node == null) return null;

        if (id < node.book.getId())
            node.left = delete(node.left, id);
        else if (id > node.book.getId())
            node.right = delete(node.right, id);
        else {
            // Node with only one child or no child
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;

            // Node with two children: get inorder successor
            Node successor = minValueNode(node.right);
            node.book = successor.book;
            node.right = delete(node.right, successor.book.getId());
        }
        return node;
    }

    private Node minValueNode(Node node) {
        Node current = node;
        while (current.left != null)
            current = current.left;
        return current;
    }

    // ==================== TRAVERSALS ====================
    public ArrayList<Book> inorder() {
        ArrayList<Book> list = new ArrayList<>();
        inorder(root, list);
        return list;
    }

    private void inorder(Node node, ArrayList<Book> list) {
        if (node != null) {
            inorder(node.left, list);
            list.add(node.book);
            inorder(node.right, list);
        }
    }

    public ArrayList<Book> preorder() {
        ArrayList<Book> list = new ArrayList<>();
        preorder(root, list);
        return list;
    }

    private void preorder(Node node, ArrayList<Book> list) {
        if (node != null) {
            list.add(node.book);
            preorder(node.left, list);
            preorder(node.right, list);
        }
    }

    public ArrayList<Book> postorder() {
        ArrayList<Book> list = new ArrayList<>();
        postorder(root, list);
        return list;
    }

    private void postorder(Node node, ArrayList<Book> list) {
        if (node != null) {
            postorder(node.left, list);
            postorder(node.right, list);
            list.add(node.book);
        }
    }

    // ==================== TREE VISUALIZATION ====================
    public void printTree() {
        System.out.println("\n===== BST VISUALIZATION =====");
        if (root == null) {
            System.out.println("(empty tree)");
            return;
        }
        printTree(root, "", false);
    }

    private void printTree(Node node, String prefix, boolean isRight) {
        if (node != null) {
            printTree(node.right, prefix + (isRight ? "        " : " |      "), true);
            System.out.println(prefix + (isRight ? " /--- " : " \\--- ") + node.book.getId() + ":" + node.book.getTitle());
            printTree(node.left, prefix + (isRight ? " |      " : "        "), false);
        }
    }

    // ==================== UTILITY ====================
    public boolean isEmpty() {
        return root == null;
    }

    public int size() {
        return inorder().size();
    }
}
