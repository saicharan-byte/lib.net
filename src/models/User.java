package models;

public class User {
    int id;
    String name;
    String email;
    String password;
    String role;

    public User(int id, String name, String email, String password, String role) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.password = password;
        this.role = role;
    }

    public int getId() { return id; }
    public String getName() { return name; }
    public String getEmail() { return email; }
    public String getPassword() { return password; }
    public String getRole() { return role; }

    public void setName(String name) { this.name = name; }
    public void setEmail(String email) { this.email = email; }
    public void setPassword(String password) { this.password = password; }
    public void setRole(String role) { this.role = role; }

    public String toFileString() {
        return id + "," + name + "," + email + "," + password + "," + role;
    }

    public static User fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length < 5) return null;
        return new User(
            Integer.parseInt(parts[0].trim()),
            parts[1].trim(),
            parts[2].trim(),
            parts[3].trim(),
            parts[4].trim()
        );
    }

    @Override
    public String toString() {
        return "| " + id + " | " + name + " | " + email + " | " + role + " |";
    }
}
