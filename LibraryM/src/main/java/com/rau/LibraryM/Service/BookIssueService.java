package com.rau.LibraryM.Service;

import com.rau.LibraryM.entity.Book;
import com.rau.LibraryM.entity.BookIssue;
import com.rau.LibraryM.repo.BookRepo;
import com.rau.LibraryM.repo.MemberRepo;
import com.rau.LibraryM.repo.BookIssueRepo;
import com.rau.LibraryM.entity.Member;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class BookIssueService {

    @Autowired
    private BookRepo bookRepo;

    @Autowired
    private MemberRepo memberRepo;

    @Autowired
    private BookIssueRepo bookIssueRepo;

    public BookIssue issueBook(String title, Long memberId, Long books){
        Book book=bookRepo.findByTitleContaining(title);

        if (book == null){
            throw new RuntimeException("Book not find with title "+title);
        }
        if (book.isIssued()){
            return null;
        }

        Member member=memberRepo.findById(memberId)
                        .orElseThrow(()-> new RuntimeException("Member not found with id "+memberId));

        book.issueBook(books);
        book.setIssued(true);
        bookRepo.save(book);
        BookIssue bookIssue=new BookIssue();

        bookIssue.setIssueDate(LocalDate.now());
        bookIssue.setBook(book);
        bookIssue.setMember(member);

        return bookIssueRepo.save(bookIssue);
    }

    public BookIssue returnBooks(String title, Long memberId, Long numberOfBooks){
        Book book=bookRepo.findByTitleContaining(title);
        if(book == null){
            throw new RuntimeException("Book not found with title "+title);
        }

        BookIssue bookIssue=bookIssueRepo.findByBook(book);
        if (book.isIssued()){
            Member member=memberRepo.findById(memberId)
                            .orElseThrow(()->new RuntimeException("Member not found with id "+memberId));

            if (bookIssue.getMember() != member){
                throw new RuntimeException("This book not issue by this member");
            }
            bookIssue.setReturnDate(LocalDate.now());
            bookIssueRepo.save(bookIssue);

            book.returnBook(numberOfBooks);
            book.setIssued(false);
            bookRepo.save(book);
        }

        return bookIssue;
    }
}
