package com.library.apiLibrary.Controllers;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.library.apiLibrary.Models.Book;
import com.library.apiLibrary.Services.BookService;

import jakarta.validation.Valid;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
@RequestMapping("/books")
@CrossOrigin("*")
public class BookController {
    @Autowired
    public BookService bookService;

    //endPoints
    @GetMapping
    public List<Book> getAllBooks() {
        return bookService.getAllBooks();
    }
    @PostMapping
    public ResponseEntity<Book> createBook(@Valid @RequestBody Book book){
        //book.setDatebuy(LocalDate.now());
        bookService.saveBook(book);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(book);
    }
    @GetMapping("/{idbook}")
    public ResponseEntity<Book> getBookById(@PathVariable Long idbook){
        return bookService.getBookById(idbook)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{idbook}")
    public ResponseEntity<Book> updateBookById(@PathVariable Long idbook, @Valid @RequestBody Book book){
        return bookService.getBookById(idbook)
                .map(found ->{
                    found.setTitle(book.getTitle());
                    found.setPrice(book.getPrice());
                    found.setDatebuy(book.getDatebuy());
                    found.setStatus(book.getStatus());
                    return ResponseEntity.ok(bookService.saveBook(found));
                })
                .orElse(ResponseEntity.notFound().build());
    }
    /*@DeleteMapping("/{id}")
    public void delete(@PathVariable Long idbook) {
        bookService.deleteBookById(idbook);
    }*/

    @DeleteMapping("/{idbook}")
    public ResponseEntity<Void> delete(@PathVariable Long idbook) {

        bookService.deleteBookById(idbook);

        return ResponseEntity.noContent().build(); // 204 NOT CONTENT
    }



    

}
