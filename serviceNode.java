public class serviceNode {
    private Service data;
    private serviceNode left;
    private serviceNode right;

    public serviceNode(Service dataObj) {
        data = dataObj;
    }

    //Getters 
    public Service getData() {
        return data;
    }

    public serviceNode getLeft() {
        return left;
    }

    public serviceNode getRight() {
        return right;
    }

    //Setters
    public void setData(Service nuevoDato) {
        data = nuevoDato;
    }

    public void setLeft(serviceNode nuevoIzq) {
        left = nuevoIzq;
    }

    public void setRight(serviceNode nuevoDer) {
        right = nuevoDer;
    }

    
}
