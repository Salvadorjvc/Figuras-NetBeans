/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.evaluacion_integral;

/**
 *
 * @author salva
 */
public class Trapecio extends Figuras  implements Metodos{
    
    public double baseMayor, baseMenor;
    
    // Constructores heredados

    public Trapecio(double baseMayor, double baseMenor, double ladoA, double ladoB) {
        super(ladoA, ladoB);
        this.baseMayor = baseMayor;
        this.baseMenor = baseMenor;
    }
   

    // Metodos heredados
    @Override
    public String mostrarFigura() {
        return super.mostrarFigura() + "Trapecio: "; 
    }
    
    private double calcularAltura(){
            double h = 
              
                (Math.sqrt(
                Math.pow(ladoA, 2) +
                Math.pow(ladoB, 2)
                ));
            
         return h;
     }
            
        
    @Override
    public String calcularArea() {
      
        return "Area: " + ((baseMayor + baseMenor) * calcularAltura())/2; 
    }

    @Override
    public String calcularPerimetro() {
        return "Perimetro: " + (baseMayor + baseMenor + ladoA + ladoB); 
    }
    
}