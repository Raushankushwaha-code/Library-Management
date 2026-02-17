package com.rau.LibraryM.repo;

import com.rau.LibraryM.entity.Book;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface BookRepo extends JpaRepository<Book,Long> {
    public Book findByTitleContaining(String name);
    public Book findByAuthorContaining(String author);
}
