
import java.util.ArrayList;
import java.util.List;

public class completeObject {
    private List<GeometricFigure> geometricFigureList;
    
    public completeObject(){
        geometricFigureList = new ArrayList<>();
    }
    
    public void addGeometricFigure(String codigo){
        try {
               GeometricFigure geometricFigure = GeometricFigureFactory.getInstance().generarGeometricFigure(codigo);
        geometricFigureList.add(geometricFigure);

        } catch (Exception e) {
            System.out.println(e.getMessage());
        }
     
    }

    public double calculateTotalArea(){
        double totalArea = 0.0;
        for (GeometricFigure geometricFigure : geometricFigureList) {
            totalArea+= geometricFigure.calcularArea();
        }
        return totalArea;
    }
}
