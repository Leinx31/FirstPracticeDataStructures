public class ServiceTree {

    // var
    private serviceNode root;

    // Constructor
    public ServiceTree() {
        root = null;
    }

    // Getter
    public serviceNode getRoot() {
        return root;
    }

    // Setter
    public void setRoot(serviceNode newRoot) {
        root = newRoot;
    }

    // Estado
    public boolean isEmpty() {
        return root == null;
    }

    //   Search
    public Service search(int idSearch) {
        if (isEmpty()) {
            System.out.println("The tree is empty\n");
            return null;
        }
        serviceNode tempNode = root;
        while (tempNode != null && tempNode.getData().getId() != idSearch) {
            if (idSearch < tempNode.getData().getId()) {
                tempNode = tempNode.getLeft();
            } else {
                tempNode = tempNode.getRight();
            }
        }
        if (tempNode == null) {
            System.out.println("The service is not on the tree\n");
            return null;
        }
        return tempNode.getData();
    }

    public void insert(Service s) {
        root = insertRec(root, s);
    }

    private serviceNode insertRec(serviceNode actual, Service s) {
        if (actual == null) {
            return new serviceNode(s);
        }
        int idNew = s.getId();
        int idActual = actual.getData().getId();

        if (idNew < idActual) {
            actual.setLeft(insertRec(actual.getLeft(), s));
        } else if (idNew > idActual) {
            actual.setRight(insertRec(actual.getRight(), s));
        } else {
            System.out.println("The key is already present in the tree\n");
        }
        return actual;
    }

    // In-Orden
    public void inOrder() {
        inOrderRec(root);
    }

    private void inOrderRec(serviceNode r) {
        if (r != null) {
            inOrderRec(r.getLeft());
            System.out.println("[" + r.getData().getId() + "] " + r.getData().getName());
            inOrderRec(r.getRight());
        }
    }

    // Pre-Orden 
    public void preOrder() {
        preOrderRec(root);
    }

    private void preOrderRec(serviceNode r) {
        if (r != null) {
            System.out.println("[" + r.getData().getId() + "] " + r.getData().getName());
            preOrderRec(r.getLeft());
            preOrderRec(r.getRight());
        }
    }

    // Post-Orden 
    public void postOrder() {
        postOrderRec(root);
    }

    private void postOrderRec(serviceNode r) {
        if (r != null) {
            postOrderRec(r.getLeft());
            postOrderRec(r.getRight());
            System.out.println("[" + r.getData().getId() + "] " + r.getData().getName());
        }
    }
}