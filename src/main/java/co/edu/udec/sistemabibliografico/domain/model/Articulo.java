/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.model;

import co.edu.udec.sistemabibliografico.domain.valueobjects.Titulo;
import co.edu.udec.sistemabibliografico.domain.valueobjects.AnioPublicacion;
import co.edu.udec.sistemabibliografico.domain.enums.TipoArticulo;

public class Articulo {
    private String id;
    private Titulo titulo;
    private Autor autor;
    private AnioPublicacion anio;
    private TipoArticulo tipo;

    public Articulo(String id, Titulo titulo, Autor autor, AnioPublicacion anio, TipoArticulo tipo) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.anio = anio;
        this.tipo = tipo;
    }

    public String getId() { return id; }
    public Titulo getTitulo() { return titulo; }
    public Autor getAutor() { return autor; }
    public AnioPublicacion getAnio() { return anio; }
    public TipoArticulo getTipo() { return tipo; }

    public void actualizarTitulo(Titulo nuevoTitulo) {
        this.titulo = nuevoTitulo;
    }
}
