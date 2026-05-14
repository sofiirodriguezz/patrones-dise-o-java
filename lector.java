public class lector implements observer {
    
    private String name;
    private Integer edad;

    public lector(String name, Integer edad){
        this.name=name;
        this.edad= edad;
    }

    @Override
    public void update(){
        System.out.println("i am " + this.name+ " and i am reading the new article");
    }
}
