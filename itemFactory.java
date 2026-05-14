public class itemFactory {
    
    private static itemFactory instance;

    private itemFactory(){

    }

    public static itemFactory getInstance(){
// La instancia es nula si es la primera vez q ejecuto el programa
        if(instance== null){
            instance = new itemFactory();

        }
        return instance;
    }

    public item createItem(Integer id){
        switch (id) {
            case (1):
                return new item("Hamburguesa", 5.0);
            case (2):
                return new item("papas", 2.0);
            case (3):
                return new item("helado",1.5);
            default:
                return null;
        }
    }



}
