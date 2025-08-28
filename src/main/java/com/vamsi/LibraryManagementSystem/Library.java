package com.vamsi.LibraryManagementSystem;

import java.util.List;

public class Library {

    private String name;
    private List<Book> books;
    private Member member;

    public Library(){}

    public void setName(String name) {
        this.name = name;
    }

    public void setBooks(List<Book> books) {
        this.books = books;
    }

    public void setMember(Member member) {
        this.member = member;
    }

    public String getName() {
        return name;
    }

    public List<Book> getBooks() {
        return books;
    }

    public Member getMember() {
        return member;
    }
}
