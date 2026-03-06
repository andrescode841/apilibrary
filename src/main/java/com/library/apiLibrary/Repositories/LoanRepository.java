package com.library.apiLibrary.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.library.apiLibrary.Models.Loan;
@Repository
public interface LoanRepository extends JpaRepository<Loan, Long>{

}
