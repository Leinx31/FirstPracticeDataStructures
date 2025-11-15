public class Medicine extends Service {
    //Atributos
    private String indication;
    private int cuantity;


    //Constructor
    public Medicine(int idObj, String nameObj, double priceObj, String indicationObj, int cuantityObj) {
        super(idObj, nameObj, priceObj);
        indication = indicationObj;
        cuantity = cuantityObj;
    }

    // Getters 
    public String indication() {
        return indication;
    }

    public int cuantity() {
        return cuantity;
    }

    //Setters
    public void setIndication(String newIndication) {
        indication = newIndication;
    }

    public void setCuantity(int newCuantity) {
        cuantity = newCuantity;
    }

   public String toString(){
        return "Id: " + id +
                "\nName: " + name +
                "\nPrice = " + price +
                "\nIndications: " + indication +
                "\nCuantity: " + cuantity;
    }
}
