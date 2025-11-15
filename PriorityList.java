public class PriorityList {
    private final Client[] clientList;
    private final int[] priorityList;
    private int actualSize;

    public PriorityList(int maximumCapacity) {
        clientList = new Client[maximumCapacity];
        priorityList = new int[maximumCapacity];
        actualSize = 0;
    }

    public int getActualSize() {
        return actualSize;
    }

    public boolean isEmpty() {
        return actualSize == 0;
    }

    public boolean isFull() {
        return actualSize == clientList.length;
    }

    public void enroll(Client c) {
        if (isFull()) {
            System.out.println("The List is Full.");
            return;
        }

        int priority;
        if (c.getPreferential()) {
            priority = 0;
        } else {
            priority = 1;
        }

        int i = actualSize - 1;
        while (i >= 0 && priority > priorityList[i]) {
            clientList[i + 1] = clientList[i];
            priorityList[i + 1] = priorityList[i];
            i--;
        }

        clientList[i + 1] = c;
        priorityList[i + 1] = priority;
        actualSize++;

        String clientType;
        if (priority == 0) {
            clientType = "Preferential";
        } else {
            clientType = "Regular";
        }

        System.out.println("Inserted: " + c.getFullName() + " (" + clientType + ")");
    }

    public Client attendNext() {
        if (isEmpty()) {
            System.out.println("The list is Empty.");
            return null;
        }

        int idx = actualSize - 1;
        Client attended = clientList[idx];
        int priority = priorityList[idx];

        clientList[idx] = null;
        priorityList[idx] = 0;
        actualSize--;

        String type;
        if (priority == 0) {
            type = "Preferential";
        } else {
            type = "Regular";
        }

        System.out.println("Attending: " + attended.getFullName() + " (" + type + ")");
        return attended;
    }

    public Client seeNext() {
        if (isEmpty()) {
            System.out.println("The list is Empty.");
            return null;
        }
        return clientList[actualSize - 1];
    }

    public void printList() {
        if (isEmpty()) {
            System.out.println("Empty list.");
            return;
        }

        System.out.println("\nActual State of the List:");
        System.out.println("------");
        for (int i = 0; i < actualSize; i++) {
            String tipo;
            if (priorityList[i] == 0) {
                tipo = "preferential";
            } else {
                tipo = "regular";
            }

            System.out.println(i + " " + clientList[i].getFullName() + " [" + tipo + "]");
        }
        System.out.println("------");

        Client next = seeNext();
        if (next != null) {
            System.out.println("next to be attended: " + next.getFullName());
        } else {
            System.out.println("next to be attended: (no one)");
        }
    }
}
