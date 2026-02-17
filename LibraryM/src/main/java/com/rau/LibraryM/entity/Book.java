package com.rau.LibraryM.entity;

import jakarta.persistence.*;

@Entity
public class Book {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String author;
    private Long numberBook;
    private boolean isIssued;


    Book() { }

    Book(String title, String author, Long numberBook){
        this.author=author;
        this.title=title;
        this.numberBook = numberBook;
    }

    public boolean isIssued() {
        return isIssued;
    }

    public void setIssued(boolean issued) {
        isIssued = issued;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Long getNumberBook() {
        return numberBook;
    }

    public void setNumberBook(Long numberBook) {
        this.numberBook = numberBook;
    }

    public void setTitle(String title){
        this.title=title;
    }

    public String getTitle(){
        return this.title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public void returnBook(Long noBook){
        this.numberBook -=noBook;
    }

    public void issueBook(Long noBook){
        this.numberBook += noBook;
    }
}

