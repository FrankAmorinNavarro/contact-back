package com.pueba.demo.services;

import java.util. *;
import com.pueba.demo.models.ContactModel;

public interface ContactServices {

    List<ContactModel> listar();
    Optional<ContactModel> obtenerNombre(String nombre);
    Optional<ContactModel> obtenerId(Integer id);
    ContactModel actualizar(Integer id, ContactModel contact);
    ContactModel guardar(ContactModel contact);
    void eliminar(Integer id);
}
