package com.pueba.demo.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pueba.demo.models.ContactModel;

@Repository
public interface ContactRepository extends JpaRepository<ContactModel, Integer>{
    Optional<ContactModel> findByNombre(String nombre);
    
}
