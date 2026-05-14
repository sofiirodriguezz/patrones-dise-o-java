
import java.util.ArrayList;
import java.util.List;

public class diario implements observable{
    
    private String name;
    private List<observer> subscriberList;

    public diario(String name){
        this.name= name;
        subscriberList = new ArrayList<>();
    }

    @Override
    public void notifyAllObservers(){

        for (observer observer : subscriberList) {
            observer.update();
        }

    }

    @Override
    public void addObserver(observer observer){
        subscriberList.add(observer);

    }

    @Override 
    public void removeObserver(observer observer){
       subscriberList.remove(observer);
    }

    public void publicar(){
        System.out.println("new issue is now online");
        notifyAllObservers();
    }

}
