public class Treatment extends Service {

    //Constructor
    public Treatment(int idObj, String nameObj, double priceObj) {
        super(idObj, nameObj, priceObj);
    }

    public String toString(){
        return "Id: " + id +
                "\nName: " + name +
                "\nPrice = " + price;
    }
}
