/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.alexisdiéguez.system;
import org.alexisdiéguez.model.Perro;

/**
 *
 * @author Alexis :D
 */
public class Principal {
    public static void main(String[] args) {
        System.out.println("Hola mundo estoy en kinal");
        Perro Perro1 = new Perro();
        Perro1.setNombre("Chuleta");
        System.out.println("El nombre del perro: "+Perro1.getNombre());
    }
}
