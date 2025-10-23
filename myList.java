// ...existing code...
public class myList {

    class Node {
        int data;
        Node next;
        Node(int data) {            // fixed: constructor inside Node with type
            this.data = data;
            this.next = null;
        }
    }

    private Node head;              // fixed: add head field

    // addFirst
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;         // fixed: insert at front
        head = newNode;
    }

    // addLast
    public void addLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        } else {
            Node currNode = head;
            while (currNode.next != null) {
                currNode = currNode.next;
            }
            currNode.next = newNode;
        }

    }

    // print
    public void printList() {   
        Node currNode = head;
        while (currNode != null) {
            System.out.print(currNode.data + " -> ");
            currNode = currNode.next;
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        myList list = new myList();
        list.addFirst(10);
        list.addFirst(20);
        list.addLast(30);
        list.printList(); 

    }

}
