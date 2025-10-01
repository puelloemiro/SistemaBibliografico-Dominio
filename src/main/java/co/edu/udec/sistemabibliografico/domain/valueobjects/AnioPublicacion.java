/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package co.edu.udec.sistemabibliografico.domain.valueobjects;

import java.time.Year;

public class AnioPublicacion {
    private final int value;

    public AnioPublicacion(int value) {
        int currentYear = Year.now().getValue();
        if (value < 1500 || value > currentYear) {
            throw new IllegalArgumentException("Año de publicación inválido");
        }
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    @Override
    public String toString() {
        return String.valueOf(value);
    }
}
