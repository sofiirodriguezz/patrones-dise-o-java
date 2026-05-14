
import java.util.ArrayList;
import java.util.List;

public class productComposite extends product {

    private List<product> productList;
    private double descuento;

    public productComposite(String name, double descuento){
        super(name);
        this.descuento=descuento;
        this.productList= new ArrayList<>();
    }

     public void addProduct(product product){
        productList.add(product);
    }

    @Override
    public double calcularPrecio(){
        double finalPrecio= 0.0;
        for (product product : productList) {
            // Si encuentra un combo, lo recorre y sino calcula el precio del individual
            finalPrecio+= product.calcularPrecio();
        }
        double finalDescuento = finalPrecio - finalPrecio*this.descuento;
        return finalDescuento;
    }
    
}
