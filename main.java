public class main{
    public static void main(String[] args) {

        // itemFactory factory = itemFactory.getInstance();

        // shop shop = new shop();

        // shop.addItem(factory.createItem(1));
        // shop.addItem(factory.createItem(2));
        // shop.addItem(factory.createItem(3));

        // System.out.println(shop.calcularPrecio());

        // tamagochi tamagochi= new tamagochi("juan");
        // System.out.println(tamagochi.getCurrentState());

        // tamagochi.eat();
        // System.out.println(tamagochi.getCurrentState());
        // tamagochi.sleep();
        // System.out.println(tamagochi.getCurrentState());

    // productSingle hamburguesa = new productSingle("hamburguesa", 5.0);
    // productSingle papas = new productSingle("papas", 2.0);
    // productSingle bebida = new productSingle("bebida", 1.0);

    // BurgerJoint burgerJoint = new BurgerJoint();

    // burgerJoint.addProduct(hamburguesa);
    // burgerJoint.addProduct(papas);
    // burgerJoint.addProduct(bebida);

    // System.out.println(burgerJoint.calcularCartPrice());

    // productComposite productComposite= new productComposite("Combo 1", 0.1);
    // productComposite.addProduct(hamburguesa);
    // productComposite.addProduct(papas);
    // productComposite.addProduct(bebida);

    // burgerJoint.addProduct(productComposite);

    // productComposite megaProductComposite = new productComposite("Mega Combo", 0.25);
    // megaProductComposite.addProduct(productComposite);
    // megaProductComposite.addProduct(productComposite);
    // megaProductComposite.addProduct(productComposite);
    // megaProductComposite.addProduct(productComposite);
    // megaProductComposite.addProduct(papas);

    // burgerJoint.addProduct(megaProductComposite);

    // System.out.println(burgerJoint.calcularCartPrice());

    // completeObject completeObject = new completeObject();

    // completeObject.addGeometricFigure(GeometricFigureFactory.CODE_CIRCLE);
    // completeObject.addGeometricFigure(GeometricFigureFactory.CODE_RECTANGLE);
    // completeObject.addGeometricFigure(GeometricFigureFactory.CODE_SQUARE);
    // completeObject.addGeometricFigure(GeometricFigureFactory.CODE_TRIANGLE);

    // System.out.println(completeObject.calculateTotalArea());

    // lector lector = new lector("peter", 16);
    // lector otroLector = new lector("norma", 60);

    // diario diario = new diario("Daily bugel");

    // diario.addObserver(lector);
    // diario.addObserver(otroLector);

    // diario.publicar();
   
    location location = new location(50, 100);
    location location1 = new location(20,300);

    map map = new map(location, new movementStrategyWalking());

    System.out.println(map.calculateTimeLocation(location1));

    map.setMovementStrategy(new movementStrategyCar(true));

     System.out.println(map.calculateTimeLocation(location1));


}
}