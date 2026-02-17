package com.rau.LibraryM.Controller;

import com.rau.LibraryM.entity.Book;
import com.rau.LibraryM.Service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/book")
public class BookController {

    @Autowired
    private BookService bookService;

    @GetMapping("/findAll")
    public ResponseEntity<List<Book>> findAllBooks(){
        return ResponseEntity.ok(bookService.getAllBooks());
    }

    @GetMapping
    public ResponseEntity<Book> searchByTitle(@RequestParam String title){
        Book book=bookService.searchBookByTitle(title);
        if (book == null){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.status(HttpStatus.OK).body(book);
    }

    @PostMapping("/addBook")
    public void addBook(@RequestBody Book book){
        bookService.addBook(book);
    }

    @PatchMapping("/updateTitle")
    public ResponseEntity<Book> updateTitle(@RequestParam Long id,@RequestParam String title){
        return ResponseEntity.ok(bookService.updateBook(id,title));
    }

    @DeleteMapping
    public ResponseEntity<Void> removeBook(@RequestParam Long id){
        bookService.removeBook(id);
        return ResponseEntity.ok().build();
    }

   // public ResponseEntity<Book>
}

