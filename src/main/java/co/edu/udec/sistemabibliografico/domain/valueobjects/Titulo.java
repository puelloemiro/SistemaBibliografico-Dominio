/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.valueobjects;




public class Titulo {
    private final String value;

    public Titulo(String value) {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("El título no puede estar vacío");
        }
        if (value.length() > 200) {
            throw new IllegalArgumentException("El título no puede tener más de 200 caracteres");
        }
        this.value = value;
    }

    public String getValue() {
        return value;
    }

    @Override
    public String toString() {
        return value;
    }
}
