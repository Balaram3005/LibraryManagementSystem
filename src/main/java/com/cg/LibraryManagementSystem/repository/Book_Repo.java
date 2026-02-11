package com.cg.LibraryManagementSystem.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.cg.LibraryManagementSystem.entity.Book;
@Repository
public interface Book_Repo extends JpaRepository<Book, Integer>{
	Book findByTitle(String title);
	@Query("SELECT DISTINCT b.category FROM Book b")
	List<String> findDistinctCategories();


}
