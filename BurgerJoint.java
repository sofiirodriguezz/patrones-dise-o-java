
import java.util.ArrayList;
import java.util.List;

public class BurgerJoint{

    private List<product> productCart;

    public BurgerJoint(){
        productCart= new ArrayList<>();
    }

    public void addProduct(product product){
        productCart.add(product);
    }

    public double calcularCartPrice(){
        double finalPrice= 0.0;
        for (product product : productCart) {
            finalPrice += product.calcularPrecio();
        }
        return finalPrice;
    }
    
}
