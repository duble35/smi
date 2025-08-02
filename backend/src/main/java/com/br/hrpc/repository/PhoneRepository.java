package com.br.hrpc.repository;
import com.br.hrpc.model.PhoneBook;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PhoneRepository extends JpaRepository<PhoneBook, Long> {
    
}
