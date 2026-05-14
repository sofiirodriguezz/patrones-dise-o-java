public class triangulo implements GeometricFigure{
    private double base;
    private double altura;

    public triangulo(double base, double altura){
        this.base= base;
        this.altura= altura;
    }

    @Override
    public double calcularArea(){
        return this.base*this.altura /2;
    }
}