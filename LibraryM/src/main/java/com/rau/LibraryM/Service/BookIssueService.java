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

    public BookIssue issueBook(String title, Long memberId){
        Book book=bookRepo.findByTitleContaining(title);
        if (book.isIssued()){
            return null;
        }
        book.setIssued(true);
        book.issueBook(2L);
        bookRepo.save(book);
        BookIssue bookIssue=new BookIssue();

        bookIssue.setIssueDate(LocalDate.now());
        bookIssue.setBook(book);
        Member member=memberRepo.findById(memberId).orElseThrow(()->new RuntimeException("Member not Found with ID: "+memberId));
        bookIssue.setMember(member);

        return bookIssueRepo.save(bookIssue);
    }
}
