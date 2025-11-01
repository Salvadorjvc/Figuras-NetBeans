package com.mycompany.evaluacion_integral;

/**
 *
 * @author salva
 */
// Abstract proteje la clase, y nunca se le puede llamar como objeto, pero si funcionan las herencias
public abstract class Figuras {
    
    //Atributos (protected,oculta los metodos a la vista, pero si puede tener herencias y heredar)
    protected double ladoA, ladoB;
    
    //Constructor

    public Figuras(double ladoA, double ladoB) {
        this.ladoA = ladoA;
        this.ladoB = ladoB;
    }
    
    //Metodo
    public String mostrarFigura(){
        return  "\nFigura: ";
    }
     
}
