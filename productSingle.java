public class productSingle extends product{
    
    private double precio;

    public productSingle(String name, double precio){
        super(name);
        this.precio=precio;
    }

    @Override
    public double calcularPrecio(){
        return precio;
    }
}
