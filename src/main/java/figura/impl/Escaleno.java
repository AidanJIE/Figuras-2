package figura.impl;

import lombok.Data;

@Data
public class Escaleno extends Isoceles{

    private double lado2;

    @Override
    public double perimetro() {
        return lado1 + lado2 + base;
    }
}
