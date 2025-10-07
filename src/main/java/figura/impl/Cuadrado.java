package figura.impl;

import figura.Figuras;
import lombok.Data;

@Data

public class Cuadrado extends Figuras {

    private double lado;

    @Override
    public double perimetro() {
        return 0;
    }

    @Override
    public double area() {
        return 0;
    }

    public void setLado(int i) {
    }
}
