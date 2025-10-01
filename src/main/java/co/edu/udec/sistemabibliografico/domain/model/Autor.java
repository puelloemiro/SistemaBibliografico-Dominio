/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.model;

import co.edu.udec.sistemabibliografico.domain.valueobjects.Email;

public class Autor {
    private String id;
    private String nombre;
    private Email email;

    public Autor(String id, String nombre, Email email) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre del autor no puede estar vacío");
        }
        this.id = id;
        this.nombre = nombre;
        this.email = email;
    }

    public String getId() { 
        return id; 
    }

    public String getNombre() { 
        return nombre; 
    }

    public Email getEmail() { 
        return email; 
    }
}
