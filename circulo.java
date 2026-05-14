public class circulo implements GeometricFigure{
    private double radio;

    public circulo(double radio){
        this.radio=radio;
    }

    @Override
    public double calcularArea(){
        return Math.PI * this.radio*this.radio;
    }



}
