/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.factory;
import co.edu.udec.sistemabibliografico.domain.model.Articulo;
import co.edu.udec.sistemabibliografico.domain.model.Autor;
import co.edu.udec.sistemabibliografico.domain.valueobjects.Titulo;
import co.edu.udec.sistemabibliografico.domain.valueobjects.AnioPublicacion;
import co.edu.udec.sistemabibliografico.domain.enums.TipoArticulo;
import co.edu.udec.sistemabibliografico.domain.exceptions.DomainException;

public class ArticuloFactory {

    public static Articulo crearArticulo(
            String id,
            Titulo titulo,
            Autor autor,
            AnioPublicacion anio,
            TipoArticulo tipo
    ) {
        if (id == null || id.isBlank()) {
            throw new DomainException("El ID del artículo no puede ser nulo o vacío");
        }
        if (autor == null) {
            throw new DomainException("El autor no puede ser nulo");
        }
        if (titulo == null) {
            throw new DomainException("El título no puede ser nulo");
        }
        return new Articulo(id, titulo, autor, anio, tipo);
    }
}
