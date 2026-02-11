package com.cg.LibraryManagementSystem.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.cg.LibraryManagementSystem.entity.Book;
import com.cg.LibraryManagementSystem.repository.Book_Repo;

@Service
public class Book_ServiceImp implements Book_Service{
	@Autowired
	Book_Repo repo;

	@Override
	public List<Book> getAllBooks() {
		List<Book> list=repo.findAll();
		return list;
	}

	@Override
	public Book getBook(int id) {
		Book b=repo.findById(id).get();
		return b;
	}

	@Override
	public void saveBook(Book book) {
		
		repo.save(book);
	}

	@Override
	public Book updateBook(int id, Book book) {
	    Book b1 = repo.findById(id).orElseThrow(() -> new RuntimeException("Book not found"));
	    b1.setTitle(book.getTitle());
	    b1.setAuthor(book.getAuthor());
	    b1.setCategory(book.getCategory());
	    b1.setQuantity(book.getQuantity());
	    b1.setPrice(book.getPrice());
	    repo.save(b1);  // important!
	    return b1;
	}


	@Override
	public void deleteBook(int id) {
		Book b=repo.findById(id).get();
		repo.delete(b);
	}

	@Override
	public List<String> getAllCategories() {
		List<String> list=repo.findDistinctCategories();
		return list;
	}
	

}
