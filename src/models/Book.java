package models;

public class Book {
    int id;
    String title;
    String author;
    String category;
    int year;
    int quantity;
    int available;

    public Book(int id, String title, String author, String category, int year, int quantity, int available) {
        this.id = id;
        this.title = title;
        this.author = author;
        this.category = category;
        this.year = year;
        this.quantity = quantity;
        this.available = available;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public String getCategory() { return category; }
    public int getYear() { return year; }
    public int getQuantity() { return quantity; }
    public int getAvailable() { return available; }

    public void setTitle(String title) { this.title = title; }
    public void setAuthor(String author) { this.author = author; }
    public void setCategory(String category) { this.category = category; }
    public void setYear(int year) { this.year = year; }
    public void setQuantity(int quantity) { this.quantity = quantity; }
    public void setAvailable(int available) { this.available = available; }

    public String toFileString() {
        return id + "," + title + "," + author + "," + category + "," + year + "," + quantity + "," + available;
    }

    public static Book fromFileString(String line) {
        String[] parts = line.split(",");
        if (parts.length < 7) return null;
        return new Book(
            Integer.parseInt(parts[0].trim()),
            parts[1].trim(),
            parts[2].trim(),
            parts[3].trim(),
            Integer.parseInt(parts[4].trim()),
            Integer.parseInt(parts[5].trim()),
            Integer.parseInt(parts[6].trim())
        );
    }

    @Override
    public String toString() {
        return "| " + id + " | " + title + " | " + author + " | " + category + " | " + year + " | Qty:" + quantity + " | Avail:" + available + " |";
    }
}
