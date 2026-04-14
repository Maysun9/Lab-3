package org.example;

import java.util.ArrayList;
import java.util.List;

public class Book extends Media {
    private int stock;
    private List<Review> review;
    public Book() {
    }
    public Book(String title, String auteur, String ISBN, double price, int stock) {
        super(title, auteur, ISBN, price);
        this.stock = stock;
        this.review = new ArrayList<>();
    }
    public int getStock() {
        return stock;
    }
    public void setStock(int stock) {
        this.stock = stock;
    }
    public List<Review> getReview() {
        return review;
    }
    public void setReview(List<Review> review) {
        this.review = review;
    }
    public void addReview(Review review) {
        this.review.add(review);
    }
    public double getAverageRating() {
        if (review.isEmpty()) {
            return 0.0;
        }
        double sum = 0;

        for (Review r : review) {
            sum += r.getRating();
        }
        return sum / review.size();
    }
    public void purchase(User user) {
        // System.out.println(getTitle() + "by" + getAuteur() +"stock"+ (stock-1)); NEED LOOP
        if (stock > 0) {
            stock--;
            user.getPurchased_media().add(this);
            System.out.println(user.getUser_name() + " purchased the book: " + getTitle());
        } else {
            System.out.println("can not purchase the book " + getTitle() + " is out of stock");
        }
    }
    public boolean isBestseller() {
        if (4.5 <= getAverageRating()) {
            return getAverageRating() >= 4.5;
        } else {
            return false;
        }
    }
    public void restock(int quantity) {
        this.stock += quantity;
        System.out.println(getTitle() + " restocked quantity: " + this.stock);
    }
    @Override
    public String getMediaType() {
        return isBestseller() ? "Bestselling Book" : "Book";
    }
    @Override
    public String toString() {
        return "Book {" +
                "Title='" + getTitle() + '\'' +
                ", Auteur='" + getAuteur() + '\'' +
                ", ISBN='" + getISBN() + '\'' +
                ", Price=" + getPrice() +
                ", Quantity In Stock=" + stock +
                ", Average Rating=" + getAverageRating() +
                ", Media Type=" + getMediaType() +
                '}';
    }
}
