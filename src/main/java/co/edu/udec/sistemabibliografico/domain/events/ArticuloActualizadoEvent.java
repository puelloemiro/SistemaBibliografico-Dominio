/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.events;

import java.time.LocalDateTime;

public class ArticuloActualizadoEvent {
    private final String articuloId;
    private final String nuevoTitulo;
    private final LocalDateTime fechaEvento;

    public ArticuloActualizadoEvent(String articuloId, String nuevoTitulo) {
        this.articuloId = articuloId;
        this.nuevoTitulo = nuevoTitulo;
        this.fechaEvento = LocalDateTime.now();
    }

    public String getArticuloId() {
        return articuloId;
    }

    public String getNuevoTitulo() {
        return nuevoTitulo;
    }

    public LocalDateTime getFechaEvento() {
        return fechaEvento;
    }
}