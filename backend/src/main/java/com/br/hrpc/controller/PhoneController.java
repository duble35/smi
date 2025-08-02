package com.br.hrpc.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.br.hrpc.model.PhoneBook;
import com.br.hrpc.repository.PhoneRepository;

@RestController
@RequestMapping("/phone")
public class PhoneController {
    @Autowired
    private PhoneRepository phoneRepository;

    @PostMapping("/add")
    public PhoneBook addPhone(@RequestBody PhoneBook phoneBook){
        
        if(
            phoneBook.getDepartament() == null || phoneBook.getDepartament().isEmpty() ||
            phoneBook.getOwner() == null || phoneBook.getOwner().isEmpty() ||
            phoneBook.getPhone() == null || phoneBook.getPhone().isEmpty()
        ) {
            throw new IllegalArgumentException("Department cannot be null or empty");
        }
        
        return phoneRepository.save(phoneBook);
    }

    @GetMapping
    public List<PhoneBook> getAllPhones() {
        return phoneRepository.findAll();
    }

    @GetMapping("/{id}")
    public Optional<PhoneBook> getPhoneById(@PathVariable Long id) {
        return phoneRepository.findById(id);
    }

    @PutMapping("/update/{id}")
    public PhoneBook updatePhone(@PathVariable Long id, @RequestBody PhoneBook phoneBook) {
        if (!phoneRepository.existsById(id)) {
            throw new IllegalArgumentException("Phone entry with ID " + id + " does not exist");
        }
        phoneBook.setId(id);
        phoneBook.setDepartament(
            phoneBook.getDepartament() != null ? phoneBook.getDepartament() : phoneRepository.findById(id).get().getDepartament()
        );
        phoneBook.setOwner(
            phoneBook.getOwner() != null ? phoneBook.getOwner() : phoneRepository.findById(id).get().getOwner()
        );
        phoneBook.setPhone(
            phoneBook.getPhone() != null ? phoneBook.getPhone() : phoneRepository.findById(id).get().getPhone()
        );
        if (
            phoneBook.getDepartament() == null || phoneBook.getDepartament().isEmpty() ||
            phoneBook.getOwner() == null || phoneBook.getOwner().isEmpty() ||
            phoneBook.getPhone() == null || phoneBook.getPhone().isEmpty()
        ) {
            throw new IllegalArgumentException("Department, owner, and phone cannot be null or empty");
        }
        return phoneRepository.save(phoneBook);
    }

    @DeleteMapping("/delete/{id}")
    public void deletePhone(@PathVariable Long id) {
        if (!phoneRepository.existsById(id)) {
            throw new IllegalArgumentException("Phone entry with ID " + id + " does not exist");
        }
        phoneRepository.deleteById(id);
    }

}
