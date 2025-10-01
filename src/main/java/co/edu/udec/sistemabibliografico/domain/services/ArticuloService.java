/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.services;

import co.edu.udec.sistemabibliografico.domain.model.Articulo;
import co.edu.udec.sistemabibliografico.domain.valueobjects.Titulo;
import co.edu.udec.sistemabibliografico.domain.events.ArticuloActualizadoEvent;

public class ArticuloService {

    public ArticuloActualizadoEvent cambiarTitulo(Articulo articulo, Titulo nuevoTitulo) {
        if (articulo == null) {
            throw new IllegalArgumentException("El artículo no puede ser nulo");
        }

        articulo.actualizarTitulo(nuevoTitulo);

        return new ArticuloActualizadoEvent(
                articulo.getId(),
                nuevoTitulo.getValue()
        );
    }
}
