public class tamagochiStateHungry implements tamagochiState{

    @Override
    public tamagochiState play(){
        return this;
    }
    @Override
    public tamagochiState getFood(){
        return new tamagochiStateHappy();
    }
    @Override
    public tamagochiState goToSleep(){
        return this;
    }
    
}
