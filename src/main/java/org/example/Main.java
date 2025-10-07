package org.example;

import figura.Figuras;
import figura.impl.Cuadrado;
import figura.impl.Equilatero;
import figura.impl.Triangulo;
import lombok.Data;

@Data
public class Main {
    public static void main(String[] args) {

        Figuras figuras = new Cuadrado();
        Triangulo triangulo = null;

        ((Cuadrado)figuras).setLado(5);
        figuras = new Equilatero( );
        triangulo = (Triangulo) figuras;
        triangulo.setBase(5);
        triangulo.setAltura(6);
        imprimir( figuras );

    }
    public static void imprimir(Figuras figuras){
        System.out.println(figuras.area());
        System.out.println(figuras.perimetro());
    }
}