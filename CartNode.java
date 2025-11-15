public class CartNode {

    //Atributos
    private Service service;
    private int cuantity;
    private CartNode next;

    public CartNode(Service serviceObj, int cuantityOBJ) {
        service = serviceObj;
        cuantity = cuantityOBJ;
        next = null;
    }

    //Get
    public Service getService() {
        return service;
    }
    public int getCuantity() {
        return cuantity;
    }
    public CartNode getNext() {
        return next;
    }

    //Set
    public void setServicio(Service nuevoservicio) {
        service = nuevoservicio;
    }

    public void setCuantity(int nuevaCantidad) {
        cuantity = nuevaCantidad;
    }

    public void setNext(CartNode nuevoSiguiente) {
        next = nuevoSiguiente;
    }

    public String toString() {
        return "Service: " + service +
                "\nCuantity: " + cuantity;
    }


    
}
