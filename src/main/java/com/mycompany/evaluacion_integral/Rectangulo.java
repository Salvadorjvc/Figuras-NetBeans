/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.evaluacion_integral;

/**
 *
 * @author salva
 */
public class Rectangulo extends Figuras implements  Metodos{

    public Rectangulo(double ladoA, double ladoB) {
        super(ladoA, ladoB);
    }
    
    //Metodo heredado
    @Override
    public String mostrarFigura(){
         return super.mostrarFigura() +  "Rectangulo: "; // super. es un llamado a un metodo
        
    }

    @Override
    public String calcularArea() {
         return "Area: "+ (ladoA * ladoB);
    }

    @Override
    public String calcularPerimetro() {
        return "Perimetro: "+(ladoA + ladoA + ladoB + ladoB);
    }
}
