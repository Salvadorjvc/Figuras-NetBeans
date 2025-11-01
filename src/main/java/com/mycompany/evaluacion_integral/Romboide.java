/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.evaluacion_integral;

/**
 *
 * @author salva
 */
public class Romboide extends Figuras  implements Metodos{
    
    
    // Constructores heredados
    public Romboide(double ladoA, double ladoB) {
        super(ladoA, ladoB);
    }

    
    // Metodos heredados
    @Override
    public String mostrarFigura() {
        return super.mostrarFigura() + "Romboide:  "; 
    }
    
    @Override
    public String calcularArea() {
        return "Area: " + (ladoA * ladoB); 
    }

    @Override
    public String calcularPerimetro() {
        return "Perimetro: " +(ladoA + ladoA + ladoB + ladoB); 
    }
    
}