/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.evaluacion_integral;

/**
 *
 * @author salva
 */
public class Triangulo extends Figuras implements Metodos{
    
    private double ladoC;

    public double getLadoC() {
        return ladoC;
    }

    public void setLadoC(double ladoC) {
        this.ladoC = ladoC;
    }
    
    

    public Triangulo(double ladoC, double ladoA, double ladoB) {
        super(ladoA, ladoB);
        this.ladoC = ladoC;
    }

   

    // el override se puede poner tmb con clic derecho, insert code. (Override es heredar un metodo y sobreescribirlo)
    @Override
    public String mostrarFigura() {
        return super.mostrarFigura() + "Triangulo: "; 
    }

    // este override que era de un abstract, se hace con clic derecho, insert code, implement method.
    @Override
    public String calcularArea() {
        
      double h = 
                (Math.sqrt(
                Math.pow(ladoA, 2) +
                Math.pow(ladoB, 2)
                ));
        
        return "Area: "+ (ladoB * h/2);
      
    }

    @Override
    public String calcularPerimetro() {
       
       
        
        return "Perimetro: " +( ladoA + ladoB + ladoC);
    }
   
}