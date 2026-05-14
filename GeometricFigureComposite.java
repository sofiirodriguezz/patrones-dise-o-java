
import java.util.ArrayList;
import java.util.List;

public class GeometricFigureComposite implements GeometricFigure {

    private List<GeometricFigure> figureList;

    public GeometricFigureComposite(){
        figureList = new ArrayList<>();
    }
    public void addGeometrigFigure(GeometricFigure geometricFigure){
        figureList.add(geometricFigure);
    }
    @Override
    public double calcularArea(){
        double finalArea = 0.0;
        for (GeometricFigure geometricFigure : figureList) {
            finalArea += geometricFigure.calcularArea();
        }
        return finalArea;
    }
    

}
