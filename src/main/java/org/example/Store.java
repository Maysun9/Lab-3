package org.example;

import java.util.ArrayList;
import java.util.List;


public class Store {
    private List<User> users;    // faced an error so change it to users
    private List<Media> mediaList;
    public Store() {
        this.users = new ArrayList<>();
        this.mediaList = new ArrayList<>();
    }
    public List<User> getUser() {
        return users;
    }
    public void setUser(List<User> user) {
        this.users = user;
    }
    public List<Media> getMediaList() {
        return mediaList;
    }
    public void setMediaList(List<Media> mediaList) {
        this.mediaList = mediaList;
    }
    public void addUser(User user) {
        users.add(user);
        System.out.println("User added: " + user.getUser_name());
    }
    public List<User> displayUser() {
        return users;
    }
    public void addMedia(Media media) {
        mediaList.add(media);
        System.out.println("Media added: " + media.getTitle());
    }
    public List<Media> displayMedias() {
        return mediaList;
    }
    public Book searchBook(String title) {
        for (Media media : mediaList) {
            if (media instanceof Book && media.getTitle().equalsIgnoreCase(title)) {
                return (Book) media;
            }
        }
        return null;
    }
    public Store(List<User> user, List<Media> mediaList) {
        this.users = user;
        this.mediaList = mediaList;
    }
}