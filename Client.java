public class Client {
    //Atributos del cliente

    private String fullName;
    private String idCedula;
    private boolean preferential;
    private CartList cart;

    //Metodos
    //Constructor 
    public Client(String fullNameOBJ, String idCedulaOBJ, boolean preferentialOBJ) {
        fullName = fullNameOBJ;
        idCedula = idCedulaOBJ;
        preferential = preferentialOBJ;
        cart = new CartList();
    }

    //Getters 
    public String getFullName() {
        return fullName;
    }
    public String getIdCedula() {
        return idCedula;
    }

    public boolean getPreferential() {
        return preferential;
    }

    public CartList getCart() {
        return cart;
    }

    //Setters 
    public void setFullName(String newFullName) {
        fullName = newFullName;
    }

    public void setCart(CartList newCart) {
        cart = newCart;
    }

    public String toString() {
        return  "Full Name: " + fullName +
                "\nId: " + idCedula;
    }
}
