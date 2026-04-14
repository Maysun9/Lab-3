package org.example;

import java.util.ArrayList;
import java.util.Stack;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Book b1 = new Book("Java", "Majd", "197352719384", 300.0, 40);
        Novel n1 = new Novel("It ends with us", "Collen Hover", "837672398", 92, 9, "Drama");
        AcademicBook a1 = new AcademicBook("Oxford Academic book", "Oxford", "09276820", 60.5, 7, "Acadmic book");
        Music m1 = new Music("Save ur tears", "the weekend", "172928", 378.8, "the weekend");
        Movie f1 = new Movie("Back in Action", "seit gorden", "2201062", 90.5, 114);
        User u1 = new User("Yona", "yona@gmail.com", new ArrayList<>(), new ArrayList<>());
//store
        System.out.println("=====store====");
        Store s1 = new Store();
        s1.addUser(u1);
        s1.addMedia(b1);
        s1.addMedia(n1);
        s1.addMedia(a1);
        s1.addMedia(m1);
        s1.addMedia(f1);
        //cart
        System.out.println("=====cart====");
        u1.addToCart(b1);
        u1.addToCart(n1);
        u1.addToCart(a1);
        u1.addToCart(m1);
        u1.addToCart(f1);
        //test
        System.out.println("=====test listen and watch ====");
        m1.listen(u1);
        f1.watch(u1);
        System.out.println("=====test remove ====");
        //remove
        u1.removeFromCart(a1);
        //for checkout
        System.out.println("=====checkout ====");
        u1.checkout();

Review r1= new Review(u1.getUser_name(), 3, "good");
b1.addReview(r1);
        System.out.println("Average rate " + b1.getAverageRating());
        System.out.println(u1.getUser_name() + " is watching: " + f1.getTitle() +" duration " + f1.getDuration());
        System.out.println(u1.getUser_name() + " listen to " + m1.getTitle() + " by " + m1.getArtist());
        System.out.println("Media type: " + f1.getMediaType());
        System.out.println("Media type: " + n1.getMediaType());
        // stock
        b1.restock(5);
        System.out.println(b1.getTitle() + " restocked quantity: " +b1.getStock());
        //search for book
        Book found = s1.searchBook("Java");
        if (found != null) {
            System.out.println("Book found: " + found.getTitle());
        }

    }
}