package com.CA234.Controller;

import com.CA234.Model.Book;
import com.CA234.Model.BookRecord;
import com.CA234.Service.BookService;
import org.springframework.web.bind.annotation.*;

import java.util.Collection;

@RestController
@RequestMapping("/books")   //class level
public class BookController {
private final BookService bookService;
//Constructor injection
    public BookController(BookService bookService) {
        this.bookService = bookService;
    }
    //requests -- endpoints
    @GetMapping("/all")
    public Collection<BookRecord> getAllBooks(){
        return  bookService.getAllBooks();
    }
    @GetMapping("{id}")
    public BookRecord getBookById(@PathVariable Long id){
        return bookService.getBookById(id);
    }

    @PostMapping
    public BookRecord addBook(@RequestBody BookRecord newBook){
        return bookService.saveBook(newBook);
    }

    @PutMapping("{id}")
    public BookRecord updateBook(@PathVariable Long id, @RequestBody BookRecord newBook){
      return bookService.updateBook(id, newBook);
    }

    @DeleteMapping("{id}")
    public void deleteBook(@PathVariable Long id){
        bookService.deleteBook(id);
    }
}
