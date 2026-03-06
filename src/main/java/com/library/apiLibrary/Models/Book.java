package com.library.apiLibrary.Models;

import java.time.LocalDate;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.*;

@Entity
//@Table(name="books")
public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idbook;

    @NotBlank(message = "El titulo es obligatorio")
    private String title;

    @NotNull(message = "El precio no puede ser nulo")
    @Min(value = 20000, message = "El precio no puede ser inferior a 20 mil")
    @Max(value = 80000, message = "El precio no puede exceder de 80 mil")
    private Double price;

    private LocalDate datebuy;
    private Boolean status;

    // Relacion uno a varios (un libro puede tener varios prestamos)
    @OneToMany (mappedBy = "book", cascade = CascadeType.ALL)
    @JsonManagedReference // esta relacion sea el lado uno
    private List<Loan> loans;


    public Book() {
    }


    public Book(Long idbook, @NotBlank(message = "El titulo es obligatorio") String title,
            @NotNull(message = "El precio no puede ser nulo") @Min(value = 20000, message = "El precio no puede ser inferior a 20 mil") @Max(value = 80000, message = "El precio no puede exceder de 80 mil") Double price,
            LocalDate datebuy, Boolean status, List<Loan> loans) {
        this.idbook = idbook;
        this.title = title;
        this.price = price;
        this.datebuy = datebuy;
        this.status = status;
        this.loans = loans;
    }


    public Long getIdbook() {
        return idbook;
    }


    public void setIdbook(Long idbook) {
        this.idbook = idbook;
    }


    public String getTitle() {
        return title;
    }


    public void setTitle(String title) {
        this.title = title;
    }


    public Double getPrice() {
        return price;
    }


    public void setPrice(Double price) {
        this.price = price;
    }


    public LocalDate getDatebuy() {
        return datebuy;
    }


    public void setDatebuy(LocalDate datebuy) {
        this.datebuy = datebuy;
    }


    public Boolean getStatus() {
        return status;
    }


    public void setStatus(Boolean status) {
        this.status = status;
    }


    public List<Loan> getLoans() {
        return loans;
    }


    public void setLoans(List<Loan> loans) {
        this.loans = loans;
    }

    
    




    
    

    

    
    

}
