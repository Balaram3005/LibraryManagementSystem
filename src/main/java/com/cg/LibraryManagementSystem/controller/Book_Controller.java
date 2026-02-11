package com.cg.LibraryManagementSystem.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import com.cg.LibraryManagementSystem.entity.Book;
import com.cg.LibraryManagementSystem.service.Book_Service;

@Controller
public class Book_Controller {

    @Autowired
    private Book_Service service;

    //Home 
    @GetMapping({"/", "/index"})
    public String indexPage() {
        return "index";
    }
 // Show all categories in a separate page
    @GetMapping("/categories")
    public String showCategoriesPage(Model model) {
        List<String> categories = service.getAllCategories();
        model.addAttribute("categories", categories);
        return "categories"; // Thymeleaf page name
    }

    // View all books
    @GetMapping("/books")
    public String viewBooks(Model model) {
        List<Book> books = service.getAllBooks();
        model.addAttribute("list", books);
        return "view-books";
    }

    //Add book form
    @GetMapping("/books/add")
    public String showAddForm(Model model) {
        model.addAttribute("book", new Book());
        return "add-book";
    }

    // 💾 Save book
    @PostMapping("/books/save")
    public String saveBook(@ModelAttribute("book") Book book) {
        service.saveBook(book);
        return "redirect:/books";
    }

    // ✏️ Edit book form
    @GetMapping("/books/edit/{id}")
    public String showEditForm(@PathVariable int id, Model model) {
        Book book = service.getBook(id);
        model.addAttribute("book", book);
        return "edit-book";
    }

    // 🔄 Update book
    @PostMapping("/books/update/{id}")
    public String updateBook(@PathVariable int id,
                             @ModelAttribute("book") Book book) {
        service.updateBook(id, book);
        return "redirect:/books";
    }

    // 🗑 Delete book
    @GetMapping("/books/delete/{id}")
    public String deleteBook(@PathVariable int id) {
        service.deleteBook(id);
        return "redirect:/books";
    }
}
