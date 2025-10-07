package figura.impl;

import figura.Figuras;
import lombok.Data;

import static java.lang.Math.PI;
@Data
public class Circulo extends Figuras {

    private double radio;
    @Override
    public double perimetro() {
        return radio * PI;
    }

    @Override
    public double area() {
        return radio * PI;
    }
}

