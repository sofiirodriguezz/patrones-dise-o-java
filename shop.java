
import java.util.ArrayList;
import java.util.List;

public class shop {
    public List<item> itemList;

    public shop(){
        this.itemList = new ArrayList<>();
    }

    public void addItem(item item){
        itemList.add(item);
    }

    public double calcularPrecio(){
        double totalPrecio= 0.0;
        for (item item : itemList) {
            totalPrecio+=item.getPrecio();
        }
        return totalPrecio;
    }
}
