package com.example.Librarymanagement.Service;

import com.example.Librarymanagement.Entity.Book;
import com.example.Librarymanagement.Entity.IssueRecord;
import com.example.Librarymanagement.Entity.User;
import com.example.Librarymanagement.Repository.BookRepository;
import com.example.Librarymanagement.Repository.IssueRecordRepository;
import com.example.Librarymanagement.Repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Optional;

@Service
public class IssueRecordService {
    @Autowired
    private IssueRecordRepository issueRecordRepository;

    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private UserRepository userRepository;


    public IssueRecord issueTheBook(Long bookId){


        Book book = bookRepository.findById(bookId)
                .orElseThrow(() -> new RuntimeException("Book Not Found"));

        if(book.getQuantity()<=0 || !book.getIsAvailable()){
            throw new RuntimeException("Book is not available");
        }

        String username= SecurityContextHolder.getContext().getAuthentication().getName();
        User user = userRepository.findByUsername(username)
                .orElseThrow(()-> new RuntimeException());


        IssueRecord issueRecord = new IssueRecord();
        issueRecord.setIssueDate(LocalDate.now());
        issueRecord.setDueDate(LocalDate.now().plusDays(14));
        issueRecord.setIsReturned(false);
        issueRecord.setBook(book);
        issueRecord.setUser(user);


        book.setQuantity(book.getQuantity()-1);
        if(book.getQuantity()==0)
        {
            book.setIsAvailable(false);
        }


        bookRepository.save(book);
        return issueRecordRepository.save(issueRecord);


    }

    public IssueRecord returnTheBook(Long issueRecordId){
        IssueRecord issueRecord=issueRecordRepository.findById(issueRecordId)
                .orElseThrow(()->new RuntimeException("Issue Record Not Found"));

        if(issueRecord.getIsReturned())
        {
            throw new RuntimeException("Book is already returned");
        }

        Book book =issueRecord.getBook();
        book.setQuantity(book.getQuantity()+1);
        book.setIsAvailable(true);
        bookRepository.save(book);

        issueRecord.setReturnedDate(LocalDate.now());
        issueRecord.setIsReturned(true);

        return issueRecordRepository.save(issueRecord);

    }

}
