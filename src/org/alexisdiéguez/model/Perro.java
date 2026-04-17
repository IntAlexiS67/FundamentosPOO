/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package org.alexisdiéguez.model;

/**
 *
 * @author informatica
 */
public class Perro extends Animal {
    private boolean entrenado;
    
    public void traerPelota(){
        System.out.println("El perro "+super.getNombre()+" Trae la pelota");
    }
    public boolean getEntrenado(){
        return this.entrenado;
    }
    public void setEntrenado(boolean entrenado){
        this.entrenado = entrenado;
    }
    
}
