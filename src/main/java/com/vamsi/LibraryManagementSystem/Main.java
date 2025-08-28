package com.vamsi.LibraryManagementSystem;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

    public static void main(String[] args) {

        ApplicationContext ctx= new ClassPathXmlApplicationContext("ApplicationContext.xml");

        Library library=ctx.getBean("l",Library.class);

        System.out.println("Library: " + library.getName());
        System.out.println("Member:  " + library.getMember());

        System.out.println("Books:");
        for (Book book : library.getBooks()) {
            System.out.println(book);
        }

    }
}
