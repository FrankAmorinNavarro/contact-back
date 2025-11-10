package com.pueba.demo.controllers;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.pueba.demo.models.ContactModel;
import com.pueba.demo.services.ConctactServiceImpl;

import java.util.*;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;

@RestController
@RequestMapping("/contactos")
@CrossOrigin(origins = "http://localhost:5173")
public class ContactController {

    private final ConctactServiceImpl conctactServiceImpl;

    public ContactController(ConctactServiceImpl conctactServiceImpl) {
        this.conctactServiceImpl = conctactServiceImpl;
    }

    @GetMapping("/listar")
    public List<ContactModel> listar() {
        return conctactServiceImpl.listar();
    }

    @GetMapping("/{nombre}")
    public Optional<ContactModel> obtenerNombre(@PathVariable String nombre) {
        return conctactServiceImpl.obtenerNombre(nombre);
    }

    @PostMapping("/guardar")
    public ContactModel guardar(@RequestParam("nombre") String nombre,
            @RequestParam("telefono") Integer telefono,
            @RequestParam("correo") String correo,
            @RequestParam(value = "foto", required = false) MultipartFile foto) {

        try {
            ContactModel contact = new ContactModel();
            contact.setNombre(nombre);
            contact.setTelefono(telefono);
            contact.setCorreo(correo);
            if (foto != null && !foto.isEmpty()) {
                contact.setFoto(foto.getBytes());
            }
            return conctactServiceImpl.guardar(contact);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @PutMapping("/{id}")
    public ContactModel actualizar(@PathVariable Integer id,
            @RequestParam("nombre") String nombre,
            @RequestParam("telefono") Integer telefono,
            @RequestParam("correo") String correo,
            @RequestParam(value = "foto", required = false) MultipartFile foto) {
       try {
            ContactModel contact = new ContactModel();
            contact.setNombre(nombre);
            contact.setTelefono(telefono);
            contact.setCorreo(correo);
            if (foto != null && !foto.isEmpty()) {
                contact.setFoto(foto.getBytes());
            }
            return conctactServiceImpl.actualizar(id, contact);
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Integer id) {
        conctactServiceImpl.eliminar(id);
    }

}
