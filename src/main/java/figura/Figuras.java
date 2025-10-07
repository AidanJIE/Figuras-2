package figura;

import lombok.Data;

@Data
public abstract class Figuras {

    public abstract double perimetro  ();
    public abstract double area  ();


    public void imprimir (){
    System.out.println("Figura");

    }
}
