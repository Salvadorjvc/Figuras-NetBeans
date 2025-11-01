/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.evaluacion_integral;

/**
 *
 * @author salva
 */
public class Cuadrado extends Figuras  implements Metodos{
    
    public double ladoC, ladoD;
    
    // Constructores heredados

    public Cuadrado(double ladoC, double ladoD, double ladoA, double ladoB) {
        super(ladoA, ladoB);
        this.ladoC = ladoC;
        this.ladoD = ladoD;
    }

    // Metodos heredados
    @Override
    public String mostrarFigura() {
        return super.mostrarFigura()+ "Cuadrado: "; 
    }
    
    @Override
    public String calcularArea() {
        return "Area: " + (ladoA * ladoB) ; 
    }

    @Override
    public String calcularPerimetro() {
        return "Perimetro "+ (ladoA + ladoB + ladoC + ladoD); 
    }
    
}