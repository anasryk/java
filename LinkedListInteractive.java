import java.util.Scanner;

public class LinkedListInteractive {

    static class SingleLinkedList {
        class Node {
            int data;
            Node next;
            Node(int data) { this.data = data; }
        }
        Node head;

        void insertAtFirst(int data) {
            Node newNode = new Node(data);
            newNode.next = head;
            head = newNode;
        }

        void insertAtEnd(int data) {
            Node newNode = new Node(data);
            if (head == null) head = newNode;
            else {
                Node temp = head;
                while (temp.next != null) temp = temp.next;
                temp.next = newNode;
            }
        }

        void insertAtPosition(int data, int pos) {
            if (pos <= 1 || head == null) {
                insertAtFirst(data);
                return;
            }
            Node newNode = new Node(data);
            Node temp = head;
            for (int i = 1; i < pos - 1 && temp.next != null; i++)
                temp = temp.next;
            newNode.next = temp.next;
            temp.next = newNode;
        }

        void delete(int key) {
            if (head == null) return;
            if (head.data == key) {
                head = head.next;
                return;
            }
            Node temp = head;
            while (temp.next != null && temp.next.data != key)
                temp = temp.next;
            if (temp.next != null) temp.next = temp.next.next;
        }

        void sortAscending() {
            for (Node i = head; i != null; i = i.next)
                for (Node j = i.next; j != null; j = j.next)
                    if (i.data > j.data) {
                        int t = i.data; i.data = j.data; j.data = t;
                    }
        }

        void sortDescending() {
            for (Node i = head; i != null; i = i.next)
                for (Node j = i.next; j != null; j = j.next)
                    if (i.data < j.data) {
                        int t = i.data; i.data = j.data; j.data = t;
                    }
        }

        boolean search(int key) {
            Node temp = head;
            while (temp != null) {
                if (temp.data == key) return true;
                temp = temp.next;
            }
            return false;
        }

        void display() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            Node temp = head;
            System.out.print("List: ");
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    static class DoubleLinkedList {
        class Node {
            int data;
            Node prev, next;
            Node(int data) { this.data = data; }
        }
        Node head;

        void insertAtFirst(int data) {
            Node newNode = new Node(data);
            if (head != null) head.prev = newNode;
            newNode.next = head;
            head = newNode;
        }

        void insertAtEnd(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                return;
            }
            Node temp = head;
            while (temp.next != null) temp = temp.next;
            temp.next = newNode;
            newNode.prev = temp;
        }

        void insertAtPosition(int data, int pos) {
            if (pos <= 1 || head == null) {
                insertAtFirst(data);
                return;
            }
            Node temp = head;
            Node newNode = new Node(data);
            for (int i = 1; i < pos - 1 && temp.next != null; i++)
                temp = temp.next;
            newNode.next = temp.next;
            if (temp.next != null) temp.next.prev = newNode;
            newNode.prev = temp;
            temp.next = newNode;
        }

        void delete(int key) {
            if (head == null) return;
            if (head.data == key) {
                head = head.next;
                if (head != null) head.prev = null;
                return;
            }
            Node temp = head;
            while (temp != null && temp.data != key) temp = temp.next;
            if (temp == null) return;
            if (temp.next != null) temp.next.prev = temp.prev;
            if (temp.prev != null) temp.prev.next = temp.next;
        }

        void sortAscending() {
            for (Node i = head; i != null; i = i.next)
                for (Node j = i.next; j != null; j = j.next)
                    if (i.data > j.data) {
                        int t = i.data; i.data = j.data; j.data = t;
                    }
        }

        void sortDescending() {
            for (Node i = head; i != null; i = i.next)
                for (Node j = i.next; j != null; j = j.next)
                    if (i.data < j.data) {
                        int t = i.data; i.data = j.data; j.data = t;
                    }
        }

        boolean search(int key) {
            Node temp = head;
            while (temp != null) {
                if (temp.data == key) return true;
                temp = temp.next;
            }
            return false;
        }

        void display() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            Node temp = head;
            System.out.print("List: ");
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    static class CircularLinkedList {
        class Node {
            int data;
            Node next;
            Node(int data) { this.data = data; }
        }
        Node head;

        void insertAtFirst(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                newNode.next = head;
                return;
            }
            Node temp = head;
            while (temp.next != head) temp = temp.next;
            temp.next = newNode;
            newNode.next = head;
            head = newNode;
        }

        void insertAtEnd(int data) {
            Node newNode = new Node(data);
            if (head == null) {
                head = newNode;
                newNode.next = head;
                return;
            }
            Node temp = head;
            while (temp.next != head) temp = temp.next;
            temp.next = newNode;
            newNode.next = head;
        }

        void insertAtPosition(int data, int pos) {
            if (pos <= 1 || head == null) {
                insertAtFirst(data);
                return;
            }
            Node newNode = new Node(data);
            Node temp = head;
            for (int i = 1; i < pos - 1 && temp.next != head; i++)
                temp = temp.next;
            newNode.next = temp.next;
            temp.next = newNode;
        }

        void delete(int key) {
            if (head == null) return;
            Node curr = head, prev = null;
            if (curr.data == key && curr.next == head) {
                head = null;
                return;
            }
            while (curr.next != head && curr.data != key) {
                prev = curr;
                curr = curr.next;
            }
            if (curr.data == key) {
                if (curr == head) {
                    Node last = head;
                    while (last.next != head) last = last.next;
                    head = head.next;
                    last.next = head;
                } else prev.next = curr.next;
            }
        }

        void sortAscending() {
            if (head == null) return;
            for (Node i = head; i.next != head; i = i.next)
                for (Node j = i.next; j != head; j = j.next)
                    if (i.data > j.data) {
                        int t = i.data; i.data = j.data; j.data = t;
                    }
        }

        void sortDescending() {
            if (head == null) return;
            for (Node i = head; i.next != head; i = i.next)
                for (Node j = i.next; j != head; j = j.next)
                    if (i.data < j.data) {
                        int t = i.data; i.data = j.data; j.data = t;
                    }
        }

        boolean search(int key) {
            if (head == null) return false;
            Node temp = head;
            do {
                if (temp.data == key) return true;
                temp = temp.next;
            } while (temp != head);
            return false;
        }

        void display() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            Node temp = head;
            System.out.print("List: ");
            do {
                System.out.print(temp.data + " ");
                temp = temp.next;
            } while (temp != head);
            System.out.println();
        }
    }

    // ---------- MAIN PROGRAM ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Select Linked List Type:");
        System.out.println("1. Single Linked List");
        System.out.println("2. Double Linked List");
        System.out.println("3. Circular Linked List");
        System.out.print("Enter choice: ");
        int type = sc.nextInt();

        SingleLinkedList sList = new SingleLinkedList();
        DoubleLinkedList dList = new DoubleLinkedList();
        CircularLinkedList cList = new CircularLinkedList();

        System.out.print("How many values do you want to insert? ");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " values:");

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            if (type == 1) sList.insertAtEnd(val);
            else if (type == 2) dList.insertAtEnd(val);
            else cList.insertAtEnd(val);
        }

        System.out.println("\nInitial List:");
        if (type == 1) sList.display();
        else if (type == 2) dList.display();
        else cList.display();

        while (true) {
            System.out.println("\nChoose function to perform:");
            System.out.println("1. Insert");
            System.out.println("2. Delete");
            System.out.println("3. Sort Ascending");
            System.out.println("4. Sort Descending");
            System.out.println("5. Search");
            System.out.println("6. Display");
            System.out.println("7. Exit");
            System.out.print("Enter choice: ");
            int ch = sc.nextInt();

            if (ch == 7) break;

            switch (ch) {
                case 1 -> {
                    System.out.print("Enter value to insert: ");
                    int val = sc.nextInt();
                    System.out.println("Where to insert?");
                    System.out.println("1. At Beginning");
                    System.out.println("2. At Middle (Position)");
                    System.out.println("3. At End");
                    int pos = sc.nextInt();
                    if (type == 1) {
                        if (pos == 1) sList.insertAtFirst(val);
                        else if (pos == 2) {
                            System.out.print("Enter position: ");
                            int p = sc.nextInt();
                            sList.insertAtPosition(val, p);
                        } else sList.insertAtEnd(val);
                        sList.display();
                    } else if (type == 2) {
                        if (pos == 1) dList.insertAtFirst(val);
                        else if (pos == 2) {
                            System.out.print("Enter position: ");
                            int p = sc.nextInt();
                            dList.insertAtPosition(val, p);
                        } else dList.insertAtEnd(val);
                        dList.display();
                    } else {
                        if (pos == 1) cList.insertAtFirst(val);
                        else if (pos == 2) {
                            System.out.print("Enter position: ");
                            int p = sc.nextInt();
                            cList.insertAtPosition(val, p);
                        } else cList.insertAtEnd(val);
                        cList.display();
                    }
                }

                case 2 -> {
                    System.out.print("Enter value to delete: ");
                    int val = sc.nextInt();
                    if (type == 1) sList.delete(val);
                    else if (type == 2) dList.delete(val);
                    else cList.delete(val);
                    System.out.println("After deletion:");
                    if (type == 1) sList.display();
                    else if (type == 2) dList.display();
                    else cList.display();
                }

                case 3 -> {
                    if (type == 1) sList.sortAscending();
                    else if (type == 2) dList.sortAscending();
                    else cList.sortAscending();
                    System.out.println("List sorted ascending:");
                    if (type == 1) sList.display();
                    else if (type == 2) dList.display();
                    else cList.display();
                }

                case 4 -> {
                    if (type == 1) sList.sortDescending();
                    else if (type == 2) dList.sortDescending();
                    else cList.sortDescending();
                    System.out.println("List sorted descending:");
                    if (type == 1) sList.display();
                    else if (type == 2) dList.display();
                    else cList.display();
                }

                case 5 -> {
                    System.out.print("Enter value to search: ");
                    int val = sc.nextInt();
                    boolean found = (type == 1) ? sList.search(val)
                                    : (type == 2) ? dList.search(val)
                                    : cList.search(val);
                    System.out.println(found ? "Value found!" : "Value not found.");
                }

                case 6 -> {
                    System.out.println("Current List:");
                    if (type == 1) sList.display();
                    else if (type == 2) dList.display();
                    else cList.display();
                }
            }
        }
        System.out.println("\nProgram Ended. All operations done successfully.");
        sc.close();
    }
}
