package com.rau.LibraryM.Service;

import com.rau.LibraryM.entity.Member;
import com.rau.LibraryM.repo.BookRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.rau.LibraryM.entity.Book;

import java.util.List;

@Service
public class BookService {

    @Autowired
    private BookRepo bookRepo;

    public Book searchBookByTitle(String title){
        Book book1=bookRepo.findByTitleContaining(title);
        if (book1 == null){
            return null;
        }
        return book1;
    }

    public void addBook(Book book){
        if (book == null){
            return;
        }
        bookRepo.save(book);
    }

    public Book updateBook(Long id,String title){
        Book book=bookRepo.findById(id)
                .orElseThrow(()-> new RuntimeException("Book not Found with ID: "+id));
        if (book == null){
            return null;
        }
        book.setTitle(title);
        return bookRepo.save(book);

    }

    public List<Book> getAllBooks(){

        return bookRepo.findAll();
    }

    public void removeBook(Long id){
        Book book=bookRepo.findById(id).orElseThrow(()->new RuntimeException("Book not Found With ID: "+id));
        if(book == null){
            return;
        }
        bookRepo.deleteById(id);
    }


}

