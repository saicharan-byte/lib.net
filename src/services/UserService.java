package services;

import models.User;
import dsa.AVLTree;
import filehandling.FileHandler;

import java.util.ArrayList;

public class UserService {

    private AVLTree userTree;

    public UserService() {
        userTree = new AVLTree();
        loadUsersFromFile();
    }

    // REGISTER
    public boolean registerUser(String name, String email, String password, String role) {
        // Check if email already exists
        if (userTree.searchByEmail(email) != null) {
            System.out.println("[Error] Email already registered!");
            return false;
        }

        int newId = userTree.getMaxId() + 1;
        User user = new User(newId, name, email, password, role);
        userTree.insert(user);
        saveUsersToFile();

        System.out.println("Registration successful! Your ID: " + newId);
        return true;
    }

    // LOGIN
    public User loginUser(String email, String password) {
        User user = userTree.searchByEmail(email);
        if (user == null) {
            System.out.println("[Error] Email not found!");
            return null;
        }
        if (!user.getPassword().equals(password)) {
            System.out.println("[Error] Incorrect password!");
            return null;
        }
        System.out.println("Login successful! Welcome, " + user.getName() + " (" + user.getRole() + ")");
        return user;
    }

    // FILE OPERATIONS
    public void saveUsersToFile() {
        ArrayList<User> users = new ArrayList<>();
        userTree.inorder(users);
        FileHandler.saveUsers(users);
    }

    public void loadUsersFromFile() {
        ArrayList<User> users = FileHandler.loadUsers();
        for (User user : users) {
            userTree.insert(user);
        }
    }

    // DISPLAY
    public void displayAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        userTree.inorder(users);

        if (users.isEmpty()) {
            System.out.println("No users registered.");
            return;
        }

        System.out.println("\n--- All Users ---");
        System.out.printf("%-6s %-16s %-22s %-10s%n", "ID", "Name", "Email", "Role");
        System.out.println("------------------------------------------------------");
        for (User u : users) {
            System.out.printf("%-6d %-16s %-22s %-10s%n",
                u.getId(), u.getName(), u.getEmail(), u.getRole());
        }
    }

    public User searchById(int id) {
        return userTree.search(id);
    }

    public ArrayList<User> getAllUsers() {
        ArrayList<User> users = new ArrayList<>();
        userTree.inorder(users);
        return users;
    }
}
