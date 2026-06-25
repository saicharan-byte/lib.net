package dsa;

import models.User;

public class AVLTree {

    class Node {
        User user;
        Node left, right;
        int height;

        Node(User user) {
            this.user = user;
            this.height = 1;
        }
    }

    private Node root;

    public void insert(User user) {
        root = insert(root, user);
    }

    private Node insert(Node node, User user) {
        if (node == null) return new Node(user);

        if (user.getId() < node.user.getId())
            node.left = insert(node.left, user);
        else if (user.getId() > node.user.getId())
            node.right = insert(node.right, user);
        else
            return node; // duplicate id

        node.height = 1 + Math.max(height(node.left), height(node.right));
        int balance = getBalance(node);

        // Left Left
        if (balance > 1 && user.getId() < node.left.user.getId())
            return rotateRight(node);

        // Right Right
        if (balance < -1 && user.getId() > node.right.user.getId())
            return rotateLeft(node);

        // Left Right
        if (balance > 1 && user.getId() > node.left.user.getId()) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }

        // Right Left
        if (balance < -1 && user.getId() < node.right.user.getId()) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }

        return node;
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;

        x.right = y;
        y.left = T2;

        y.height = 1 + Math.max(height(y.left), height(y.right));
        x.height = 1 + Math.max(height(x.left), height(x.right));

        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;

        y.left = x;
        x.right = T2;

        x.height = 1 + Math.max(height(x.left), height(x.right));
        y.height = 1 + Math.max(height(y.left), height(y.right));

        return y;
    }

    private int height(Node node) {
        return (node == null) ? 0 : node.height;
    }

    private int getBalance(Node node) {
        return (node == null) ? 0 : height(node.left) - height(node.right);
    }

    public User search(int id) {
        return search(root, id);
    }

    private User search(Node node, int id) {
        if (node == null) return null;
        if (id == node.user.getId()) return node.user;
        if (id < node.user.getId()) return search(node.left, id);
        return search(node.right, id);
    }

    public User searchByEmail(String email) {
        return searchByEmail(root, email);
    }

    private User searchByEmail(Node node, String email) {
        if (node == null) return null;
        if (node.user.getEmail().equalsIgnoreCase(email)) return node.user;
        User found = searchByEmail(node.left, email);
        if (found != null) return found;
        return searchByEmail(node.right, email);
    }

    public void inorder(java.util.ArrayList<User> list) {
        inorder(root, list);
    }

    private void inorder(Node node, java.util.ArrayList<User> list) {
        if (node != null) {
            inorder(node.left, list);
            list.add(node.user);
            inorder(node.right, list);
        }
    }

    public int getMaxId() {
        return getMaxId(root);
    }

    private int getMaxId(Node node) {
        if (node == null) return 0;
        if (node.right == null) return node.user.getId();
        return getMaxId(node.right);
    }
}
