package com.library.apiLibrary.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.library.apiLibrary.Models.Book;
import com.library.apiLibrary.Repositories.BookRepository;

@Service
public class BookService {
    // Inyectar el repositorio de Book
    @Autowired
    private BookRepository bookRepository;

    // Método para agregar un recurso (Book)
    public Book saveBook(Book book){
        return bookRepository.save(book);
    }

    // Método para recuperar todos los books
    public List<Book> getAllBooks(){
        return bookRepository.findAll();
    }

    public Optional<Book> getBookById(Long idbook){
        return bookRepository.findById(idbook);
    }

    public void deleteBookById(Long idbook){
        bookRepository.deleteById(idbook);
    }



}
