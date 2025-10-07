package figura.impl;

import lombok.Data;

@Data
public class Isoceles extends Triangulo{
    protected double lado1;


    @Override
    public double perimetro() {
        return 2 * lado1 + base ;
    }
}
