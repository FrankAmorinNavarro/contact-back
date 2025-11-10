package com.pueba.demo.services;

import org.springframework.stereotype.Service;
import java.util. *;

import com.pueba.demo.models.ContactModel;
import com.pueba.demo.repositories.ContactRepository;

@Service
public class ConctactServiceImpl implements ContactServices{


    private final ContactRepository contactRepository;

    public ConctactServiceImpl(ContactRepository contactRepository){
        this.contactRepository = contactRepository;
    }


    @Override
    public List<ContactModel> listar(){
        return contactRepository.findAll();
    }

    @Override
    public Optional<ContactModel> obtenerNombre(String nombre){
        return contactRepository.findByNombre(nombre);
    }

    @Override
    public Optional<ContactModel> obtenerId(Integer id){
        return contactRepository.findById(id);
    }

    @Override
    public ContactModel guardar(ContactModel contact){
        return contactRepository.save(contact);
    }

    @Override
    public ContactModel actualizar(Integer id, ContactModel contact){
        Optional<ContactModel> contactoExiste = contactRepository.findById(id);
        if(contactoExiste.isPresent()){
            ContactModel contacto = contactoExiste.get();
            contacto.setNombre(contact.getNombre());
            contacto.setTelefono(contact.getTelefono());
            contacto.setCorreo(contact.getCorreo());
            contacto.setFoto(contact.getFoto());

            return contactRepository.save(contacto);
        } else{
            return null;
        }
    }

    @Override
    public void eliminar(Integer id){
        contactRepository.deleteById(id);
    } 
}
