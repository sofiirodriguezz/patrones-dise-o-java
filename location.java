public class location{

    private double latitude;
    private double longitud;

    public location(double latitude, double longitud){
        this.latitude=latitude;
        this.longitud=longitud;
    }

    public double calcularDistancia(location location){

        double latitudeDistancia = Math.pow((this.latitude - location.latitude),2 );
        double logitudDistancia = Math.pow((this.longitud - location.longitud), 2);

        return Math.sqrt(latitudeDistancia+logitudDistancia);
    }

   
}