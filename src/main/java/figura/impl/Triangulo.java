package figura.impl;

import figura.Figuras;
import lombok.Data;

@Data

public abstract class Triangulo extends Figuras {



    protected  double altura  ;
    protected  double  base ;

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getBase() {
        return base;
    }

    public void setBase(double base) {
        this.base = base;
    }

    @Override
    public double area() {
        return base*altura / 2;
    }
}


