public class map{

    private location currentLocation;
    private movementStrategy movementStrategy;

    public map(location currentLocation, movementStrategy movementStrategy){
        this.currentLocation=currentLocation;
        this.movementStrategy= movementStrategy;
    }

    public double calculateTimeLocation(location location){

        double distance = currentLocation.calcularDistancia(location);
        return movementStrategy.calculateTime(distance);
    }

    public void setMovementStrategy(movementStrategy movementStrategy){
        this.movementStrategy = movementStrategy;
    }

}