public class item {
    private String name;
    private double precio;

    public item(String name, double precio){
        this.name =name;
        this.precio = precio;
    }

    public double getPrecio(){
        return this.precio;
    }
}
