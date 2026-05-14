public class movementStrategyWalking implements movementStrategy{

    @Override
    public double calculateTime(double distance) {
        return distance/5;
    }
    
}
