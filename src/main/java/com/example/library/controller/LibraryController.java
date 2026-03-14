package com.example.library.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.example.library.model.Book;

@RestController
public class LibraryController {

    List<Book> bookList = new ArrayList<>();

    // 1 Welcome message
    @GetMapping("/welcome")
    public String welcome() {
        return "Welcome to Online Library System";
    }

    // 2 Count of books
    @GetMapping("/count")
    public int count() {
        return 100;
    }

    // 3 Book price
    @GetMapping("/price")
    public double price() {
        return 499.99;
    }

    // 4 List of book titles
    @GetMapping("/books")
    public List<String> books() {
        List<String> titles = new ArrayList<>();
        titles.add("Java Programming");
        titles.add("Spring Boot Guide");
        titles.add("Data Structures");
        return titles;
    }

    // 5 Book details using PathVariable
    @GetMapping("/books/{id}")
    public String getBook(@PathVariable int id) {
        return "Details of book with ID: " + id;
    }

    // 6 Search book using request parameter
    @GetMapping("/search")
    public String searchBook(@RequestParam String title) {
        return "Searching for book: " + title;
    }

    // 7 Author name
    @GetMapping("/author/{name}")
    public String author(@PathVariable String name) {
        return "Books written by author: " + name;
    }

    // 8 Add book using POST
    @PostMapping("/addbook")
    public String addBook(@RequestBody Book book) {
        bookList.add(book);
        return "Book added successfully!";
    }

    // 9 View all books
    @GetMapping("/viewbooks")
    public List<Book> viewBooks() {
        return bookList;
    }
}