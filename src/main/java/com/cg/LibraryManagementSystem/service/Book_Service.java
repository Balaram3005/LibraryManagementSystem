package com.cg.LibraryManagementSystem.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.cg.LibraryManagementSystem.entity.Book;

public interface Book_Service {
	public List<Book> getAllBooks();
	public Book getBook(int id);
	public void saveBook(Book book);
	public Book updateBook(int id,Book book);
	public void deleteBook(int id);
	public List<String> getAllCategories();

}
