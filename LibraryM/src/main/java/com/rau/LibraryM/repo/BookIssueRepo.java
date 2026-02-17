package com.rau.LibraryM.repo;

import com.rau.LibraryM.entity.Book;
import com.rau.LibraryM.entity.BookIssue;
import org.springframework.data.jpa.repository.JpaRepository;

public interface BookIssueRepo extends JpaRepository<BookIssue,Long> {
    BookIssue findByBook(Book book);
}
