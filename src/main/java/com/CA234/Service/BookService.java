package com.CA234.Service;

import com.CA234.Model.Book;
import com.CA234.Model.BookRecord;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Service
public class BookService {
    //fake storage Map
    private Map<Long , BookRecord> books = new ConcurrentHashMap<>();
    private AtomicLong autoId = new AtomicLong(0);

    //operations
    //get All books
    public Collection<BookRecord> getAllBooks(){
        return books.values();
    }

    //get book by id
    public BookRecord getBookById(Long id){
        return books.get(id);
    }

    //save book
    public BookRecord saveBook(BookRecord newBook){
        Long bookId = newBook.id() != null ?
                newBook.id() :
                autoId.incrementAndGet();
//        newBook.setId(bookId);
        BookRecord book = new  BookRecord(bookId, newBook.title(), newBook.author());
        books.put(book.id(), book);
        return book;
    }

    //update book
//    public BookRecord UpdateBook(Long id , BookRecord newBook){
////        books.put(id, newBook);
//        books.computeIfPresent(
//                id ,
//                (key , oldValue)-> {
////                    newBook.setId(id);
////                    newBook.setAuthor( newBook.getAuthor() != null ?
////                            newBook.getAuthor() :
////                            oldValue.getAuthor() );
////                    newBook.setTitle( newBook.getTitle() != null ?
////                            newBook.getTitle() :
////                            oldValue.getTitle() );
//                    new BookRecord(
//                            id ,
//
//                            newBook.title() != null ?
//                            newBook.title() :
//                            oldValue.title(),
//
//                            newBook.author() != null ?
//                                    newBook.author() :
//                                    oldValue.author()
//
//
//                    );
//                    return oldValue;
//                }
//        );
//        return books.get(id);
//    }
public BookRecord updateBook(Long id, BookRecord newBook) {
    BookRecord updated = books.computeIfPresent(id, (key, oldBook) -> {
        String title = newBook.title() != null ? newBook.title() : oldBook.title();
        String author = newBook.author() != null ? newBook.author() : oldBook.author();

        return new BookRecord(id, title, author);
    });

    if (updated == null) {
        throw new RuntimeException("Book not found with id: " + id);
    }

    return updated;
}
    //delete book by id
    public void deleteBook(Long id){
        books.remove(id);
    }
}
