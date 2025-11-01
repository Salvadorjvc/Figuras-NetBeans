/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.evaluacion_integral;

/**
 *
 * @author salva
 */
public class Polimorfismo {

    public static void main(String[] args) {
        
        //Objetos Clase Figuras
        
        //Objeto clase Triangulo
        Triangulo objTriangulo = new Triangulo(20, 6, 10);
        
        //Objeto clase rectanguloSS
        
        Rectangulo objRectangulo = new Rectangulo(30, 15);
        
        //Objeto clase Cuadrado
        Cuadrado objCuadrado = new Cuadrado(20, 20, 20, 20);
        
        //Objeto clase Romboide
        
        Romboide objRomboide = new Romboide(15, 35);
        
        
        //Objeto clase Trapecio
        Trapecio objTrapecio = new Trapecio(15, 24, 17, 21);
               
        //Llamado de figuras
        
        // Triangulo
        System.out.println(objTriangulo.mostrarFigura());
        
        System.out.println(objTriangulo.calcularArea());
        
        System.out.println(objTriangulo.calcularPerimetro());
        
        
        // Rectangulo
        System.out.println(objRectangulo.mostrarFigura());
        
        System.out.println(objRectangulo.calcularArea());
        
        System.out.println(objRectangulo.calcularPerimetro());
        
         // Cuadrado
        System.out.println(objCuadrado.mostrarFigura());
        
        System.out.println(objCuadrado.calcularArea());
        
        System.out.println(objCuadrado.calcularPerimetro());
        
        // Romboide
        System.out.println(objRomboide.mostrarFigura());
        
        System.out.println(objRomboide.calcularArea());
        
        System.out.println(objRomboide.calcularPerimetro());
        
        
        // Trapecio
        
        System.out.println(objTrapecio.mostrarFigura());
        
        System.out.println(objTrapecio.calcularArea());
        
        System.out.println(objTrapecio.calcularPerimetro());
    }
}
