/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.factory;
import co.edu.udec.sistemabibliografico.domain.model.Articulo;
import co.edu.udec.sistemabibliografico.domain.model.Autor;
import co.edu.udec.sistemabibliografico.domain.valueobjects.Email;
import co.edu.udec.sistemabibliografico.domain.valueobjects.Titulo;
import co.edu.udec.sistemabibliografico.domain.valueobjects.AnioPublicacion;
import co.edu.udec.sistemabibliografico.domain.enums.TipoArticulo;
import co.edu.udec.sistemabibliografico.domain.exceptions.DomainException;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ArticuloFactoryTest {

    @Test
    void deberiaCrearArticuloValido() {
        Autor autor = new Autor("A1", "Gabriel García Márquez", new Email("gabo@example.com"));
        Articulo articulo = ArticuloFactory.crearArticulo(
                "ART1",
                new Titulo("Cien años de soledad"),
                autor,
                new AnioPublicacion(1967),
                TipoArticulo.LIBRO
        );

        assertNotNull(articulo);
        assertEquals("ART1", articulo.getId());
        assertEquals("Cien años de soledad", articulo.getTitulo().getValue());
        assertEquals("Gabriel García Márquez", articulo.getAutor().getNombre());
        assertEquals(1967, articulo.getAnio().getValue());
        assertEquals(TipoArticulo.LIBRO, articulo.getTipo());
    }

    @Test
    void deberiaFallarSiIdEsVacio() {
        Autor autor = new Autor("A1", "Gabriel García Márquez", new Email("gabo@example.com"));
        Exception ex = assertThrows(DomainException.class, () -> {
            ArticuloFactory.crearArticulo(
                    "",
                    new Titulo("El coronel no tiene quien le escriba"),
                    autor,
                    new AnioPublicacion(1961),
                    TipoArticulo.LIBRO
            );
        });
        assertEquals("El ID del artículo no puede ser nulo o vacío", ex.getMessage());
    }

    @Test
    void deberiaFallarSiAutorEsNulo() {
        Exception ex = assertThrows(DomainException.class, () -> {
            ArticuloFactory.crearArticulo(
                    "ART2",
                    new Titulo("Relato de un náufrago"),
                    null,
                    new AnioPublicacion(1955),
                    TipoArticulo.LIBRO
            );
        });
        assertEquals("El autor no puede ser nulo", ex.getMessage());
    }
}
