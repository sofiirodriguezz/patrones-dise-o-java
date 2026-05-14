public class rectangulo implements GeometricFigure {

    private double base;
    private double altura;

    public rectangulo(double base, double altura){
        this.base= base;
        this.altura=altura;
    }

    @Override
    public double calcularArea(){
        return this.base*this.altura;
    }
}
