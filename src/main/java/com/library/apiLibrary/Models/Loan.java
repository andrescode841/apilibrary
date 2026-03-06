package com.library.apiLibrary.Models;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonBackReference;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Loan {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idloan;

    private LocalDate dateloan;
    private LocalDate datereturn;

    // Relacion de Muchos a Uno (muchos prestamos deben ser de un libro)
    @ManyToOne
    @JoinColumn(name = "book_id")
    @JsonBackReference // lado varios de la relación
    private Book book;

    /*@ManyToOne
    @JoinColumn(name = "user_id")
    private User user;*/

    public Loan() {
    }

    public Loan(Long idloan, LocalDate dateloan, LocalDate datereturn, Book book) {
        this.idloan = idloan;
        this.dateloan = dateloan;
        this.datereturn = datereturn;
        this.book = book;
    }

    public Long getIdloan() {
        return idloan;
    }

    public void setIdloan(Long idloan) {
        this.idloan = idloan;
    }

    public LocalDate getDateloan() {
        return dateloan;
    }

    public void setDateloan(LocalDate dateloan) {
        this.dateloan = dateloan;
    }

    public LocalDate getDatereturn() {
        return datereturn;
    }

    public void setDatereturn(LocalDate datereturn) {
        this.datereturn = datereturn;
    }

    public Book getBook() {
        return book;
    }

    public void setBook(Book book) {
        this.book = book;
    }

    
    

    

    
    
    

}
