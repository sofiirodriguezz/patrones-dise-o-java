public class movementStrategyCar implements movementStrategy {
    
    private boolean traffic;

    public movementStrategyCar(boolean traffic){
        this.traffic=traffic;
    }

     @Override
    public double calculateTime(double distance) {
        if(traffic){
            return distance/40;
        }
        else{
            return distance/80;
        }
    }
    


}
