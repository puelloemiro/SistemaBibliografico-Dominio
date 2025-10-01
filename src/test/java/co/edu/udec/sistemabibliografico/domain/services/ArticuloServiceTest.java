/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.services;

import co.edu.udec.sistemabibliografico.domain.model.Articulo;
import co.edu.udec.sistemabibliografico.domain.model.Autor;
import co.edu.udec.sistemabibliografico.domain.valueobjects.Email;
import co.edu.udec.sistemabibliografico.domain.valueobjects.Titulo;
import co.edu.udec.sistemabibliografico.domain.valueobjects.AnioPublicacion;
import co.edu.udec.sistemabibliografico.domain.enums.TipoArticulo;
import co.edu.udec.sistemabibliografico.domain.events.ArticuloActualizadoEvent;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArticuloServiceTest {

    @Test
    void deberiaCambiarTituloYGenerarEvento() {
        // Arrange - crear artículo de prueba
        Autor autor = new Autor("A1", "Gabriel García Márquez", new Email("gabo@example.com"));
        Articulo articulo = new Articulo(
                "ART1",
                new Titulo("Cien años de soledad"),
                autor,
                new AnioPublicacion(1967),
                TipoArticulo.LIBRO
        );

        ArticuloService service = new ArticuloService();

        // Act - cambiar el título
        Titulo nuevoTitulo = new Titulo("El coronel no tiene quien le escriba");
        ArticuloActualizadoEvent evento = service.cambiarTitulo(articulo, nuevoTitulo);

        // Assert - verificar cambios
        assertEquals("El coronel no tiene quien le escriba", articulo.getTitulo().getValue());
        assertNotNull(evento);
        assertEquals("ART1", evento.getArticuloId());
        assertEquals("El coronel no tiene quien le escriba", evento.getNuevoTitulo());
        assertNotNull(evento.getFechaEvento());
    }
}
