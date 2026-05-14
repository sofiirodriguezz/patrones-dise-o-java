public class tamagochiStateHappy implements tamagochiState {

    @Override
    public tamagochiState play(){
        return this;
    }
    @Override
    public tamagochiState getFood(){
        return new tamagochiStateTired();
    }
    @Override
    public tamagochiState goToSleep(){
        return new tamagochiStateHungry();
    }
}
