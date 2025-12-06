package Test31;
import java.io.*;
import java.util.*;
class Book implements Serializable {
    private String isbn;
    private String title;
    private String author;
    private int stock;
    public Book(String isbn, String title, String author, int stock) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
        this.stock = stock;
    }
    public String getIsbn() { return isbn; }
    public String getTitle() { return title; }
    public String getAuthor() { return author; }
    public int getStock() { return stock; }
    public void setStock(int stock) { this.stock = stock; }
    public void borrowBook() {
        if (stock > 0) {
            stock--;
        }
    }
    public void returnBook() {
        stock++;
    }
    @Override
    public String toString() {
        return String.format("ISBN: %s, 书名: %s, 作者: %s, 库存: %d",
                isbn, title, author, stock);
    }
}
