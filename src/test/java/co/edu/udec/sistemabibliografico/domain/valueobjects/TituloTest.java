/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.valueobjects;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TituloTest {

    @Test
    void deberiaCrearTituloValido() {
        Titulo titulo = new Titulo("Cien años de soledad");
        assertEquals("Cien años de soledad", titulo.getValue());
    }

    @Test
    void deberiaFallarSiTituloEsVacio() {
        Exception ex = assertThrows(IllegalArgumentException.class, () -> new Titulo(""));
        assertEquals("El título no puede estar vacío", ex.getMessage());
    }

    @Test
    void deberiaFallarSiTituloEsMuyLargo() {
        String textoLargo = "A".repeat(201); // genera una cadena de 201 caracteres
        Exception ex = assertThrows(IllegalArgumentException.class, () -> new Titulo(textoLargo));
        assertEquals("El título no puede tener más de 200 caracteres", ex.getMessage());
    }
}
