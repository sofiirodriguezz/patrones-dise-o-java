public class GeometricFigureFactory {

    public static final String CODE_CIRCLE= "Circulo";
    public static final String CODE_RECTANGLE= "Rectangulo";
    public static final String CODE_SQUARE= "Cuadrado";
    public static final String CODE_TRIANGLE= "Triangulo";
    
    private static GeometricFigureFactory instance;

    private GeometricFigureFactory(){

    }

    public static GeometricFigureFactory getInstance(){
        if(instance ==null){
            instance= new GeometricFigureFactory();
        }
        return instance;
    }

    public GeometricFigure generarGeometricFigure(String codigo)throws Exception{

        switch (codigo) {
            case (CODE_CIRCLE):
                return new circulo(2);
            case (CODE_RECTANGLE):
                return new rectangulo(5,6 );
            case (CODE_SQUARE):
                return new rectangulo(3, 3);
            case(CODE_TRIANGLE):
                return new triangulo(10,4);
         
            default:
               throw new geoFException(codigo + "no es un codigo valido");
               
        }

    }
}
