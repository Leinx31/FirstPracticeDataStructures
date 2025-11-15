public abstract class Service {

     // Atributos
    protected int id;
    protected String name;
    protected double price;

    //Metodos
    //Constructor
    public Service(int idObj, String nameObj, double priceOBJ){
        id = idObj;
        name = nameObj;
        price = priceOBJ;
    }

    //Getters
    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    //Setters
    public void setName(String newName) {
        name = newName;
    }

    public void setPrice(double newPrice) {
        price = newPrice;
    }

    
}