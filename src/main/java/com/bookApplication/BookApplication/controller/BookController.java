package com.bookApplication.BookApplication.controller;

import com.bookApplication.BookApplication.entity.Book;
import com.bookApplication.BookApplication.service.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/book/v1")
public class BookController {
    private BookService bookService;
    @Autowired
    public BookController(BookService bookService){
        this.bookService = bookService;
    }
    @PostMapping("/addBook")
    public ResponseEntity addBook(@RequestBody Book book){
        Book saveBook =  bookService.addBook(book);
        return ResponseEntity.ok(saveBook);
    }
    @GetMapping("/getBook/{name}")
    public ResponseEntity getBookByName(@PathVariable("name") String name){
        Book bookByName  = bookService.getBookByName(name);
        return ResponseEntity.ok(bookByName);
    }
    @PutMapping("/updateBook")
    public ResponseEntity aupdateBook(@RequestBody Book book){
        Book updateBook = bookService.updateBook(book);
        return ResponseEntity.ok(updateBook);
    }
    @DeleteMapping("/deleteBook/{id}")
    public ResponseEntity<Object> deleteBook(@PathVariable("id") Integer id){
       bookService.deleteBook(id);
        return ResponseEntity.ok().build();
    }
}
