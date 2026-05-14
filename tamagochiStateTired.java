public class tamagochiStateTired implements tamagochiState {

    @Override
    public tamagochiState play(){
        return this;
    }
    @Override
    public tamagochiState getFood(){
        return this;
    }
    @Override
    public tamagochiState goToSleep(){
        return new tamagochiStateHappy();
    }
}
