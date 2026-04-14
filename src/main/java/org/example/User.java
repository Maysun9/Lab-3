package org.example;

import java.util.ArrayList;
import java.util.List;

public class User {
    private String user_name;
    private String email;
    private List<Media> purchased_media;
    private List<Media> shopping_cart;
    public User(String user_name, String email, List<Media> purchased_media, List<Media> shopping_cart) {
        this.user_name = user_name;
        this.email = email;
        this.purchased_media = new ArrayList<>();
        this.shopping_cart = new ArrayList<>();
    }
    public String getUser_name() {
        return user_name;
    }
    public void setUser_name(String user_name) {
        this.user_name = user_name;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public List<Media> getPurchased_media() {
        return purchased_media;
    }
    public void setPurchased_media(List<Media> purchased_media) {
        this.purchased_media = purchased_media;
    }
    public List<Media> getShopping_cart() {
        return shopping_cart;
    }
    public void setShopping_cart(List<Media> shopping_cart) {
        this.shopping_cart = shopping_cart;
    }
    public void addToCart(Media media) {
        shopping_cart.add(media);
        System.out.println(media.getTitle() + " is added to cart");
    }
    public void removeFromCart(Media media) {
        if (shopping_cart.remove(media)) {
            System.out.println(media.getTitle() + " is removed from the cart");
        } else {
            System.out.println(media.getTitle() + " is not found in cart");
        }
    }
    public void checkout() {
        if (shopping_cart.isEmpty()) {
            System.out.println("cart is empty");
            return;
        }
        List<Media> purchasedItems = new ArrayList<>();
        for (Media media : shopping_cart) {
            if (media instanceof Book) {
                Book book = (Book) media;
                if (book.getStock() > 0) {
                    book.purchase(this);
                    purchasedItems.add(media);
                } else {
                    System.out.println("Out of stock: " + book.getTitle());
                }
            } else {
                purchasedItems.add(media);
            }
        }
        purchased_media.addAll(purchasedItems);
        shopping_cart.clear();
        System.out.println("Checkout complete you have " + purchasedItems.size() + " items");
    }
}