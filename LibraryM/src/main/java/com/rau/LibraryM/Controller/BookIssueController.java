package com.rau.LibraryM.Controller;

import com.rau.LibraryM.Service.BookIssueService;
import com.rau.LibraryM.entity.BookIssue;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookIssue")
public class BookIssueController {

    @Autowired
    private BookIssueService issueService;

    @PostMapping("/issueBook")
    public ResponseEntity<BookIssue> issueBook(@RequestParam String title, @RequestParam Long memberId){
        return ResponseEntity.ok(issueService.issueBook(title,memberId));
    }
}
