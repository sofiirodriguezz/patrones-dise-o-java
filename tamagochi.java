public class tamagochi {
    private String name;
    private tamagochiState currentState;

    public tamagochi(String name){
        this.name= name;
        this.currentState= new tamagochiStateHappy();
    }

    public void play(){
        this.currentState= this.currentState.play();
    }
    public void sleep(){
        this.currentState= this.currentState.goToSleep();

    }
    public void eat(){

        this.currentState= this.currentState.getFood();

    }

    public tamagochiState getCurrentState(){
        return this.currentState;
    }
}
