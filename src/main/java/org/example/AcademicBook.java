package org.example;

import java.util.ArrayList;

public class AcademicBook extends Book {
    private String subject;

    public AcademicBook() {
    }
    public AcademicBook(String title, String auteur, String ISBN, double price, int stock, String subject) {
        super(title, auteur, ISBN, price, stock);
        this.subject = subject;
    }
    public String getSubject() {
        return subject;
    }
    public void setSubject(String subject) {
        this.subject = subject;
    }
    @Override
    public String getMediaType() {
        return getAverageRating() >= 4.5 ? "Bestselling AcademicBook" : "AcademicBook";
    }
    @Override
    public String toString() {
        return "AcademicBook {" +
                "Title='" + getTitle() + '\'' +
                ", Auteur='" + getAuteur() + '\'' +
                ", ISBN='" + getISBN() + '\'' +
                ", Price=" + getPrice() +
                ", Stock=" + getStock() +
                ", Subject='" + subject + '\'' +
                ", Average Rating=" + getAverageRating() +
                ", Media Type='" + getMediaType() + '\'' +
                '}';
    }
}
