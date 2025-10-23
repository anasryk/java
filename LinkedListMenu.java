import java.util.Scanner;

public class LinkedListMenu {

    // ---------- SINGLE LINKED LIST ----------
    static class SinglyList {
        class Node {
            int value;
            Node next;
            Node(int val) { value = val; }
        }
        Node start;

        void addAtFirst(int val) {
            Node newNode = new Node(val);
            newNode.next = start;
            start = newNode;
        }

        void addAtEnd(int val) {
            Node newNode = new Node(val);
            if (start == null) start = newNode;
            else {
                Node temp = start;
                while (temp.next != null) temp = temp.next;
                temp.next = newNode;
            }
        }

        void addAtPos(int val, int pos) {
            if (pos <= 1 || start == null) {
                addAtFirst(val);
                return;
            }
            Node newNode = new Node(val);
            Node temp = start;
            for (int i = 1; i < pos - 1 && temp.next != null; i++)
                temp = temp.next;
            newNode.next = temp.next;
            temp.next = newNode;
        }

        void remove(int key) {
            if (start == null) return;
            if (start.value == key) {
                start = start.next;
                return;
            }
            Node temp = start;
            while (temp.next != null && temp.next.value != key)
                temp = temp.next;
            if (temp.next != null) temp.next = temp.next.next;
        }

        void sortAsc() {
            for (Node i = start; i != null; i = i.next)
                for (Node j = i.next; j != null; j = j.next)
                    if (i.value > j.value) {
                        int t = i.value; i.value = j.value; j.value = t;
                    }
        }

        void sortDesc() {
            for (Node i = start; i != null; i = i.next)
                for (Node j = i.next; j != null; j = j.next)
                    if (i.value < j.value) {
                        int t = i.value; i.value = j.value; j.value = t;
                    }
        }

        boolean find(int key) {
            Node temp = start;
            while (temp != null) {
                if (temp.value == key) return true;
                temp = temp.next;
            }
            return false;
        }

        void show() {
            if (start == null) {
                System.out.println("List is empty");
                return;
            }
            System.out.print("List: ");
            Node temp = start;
            while (temp != null) {
                System.out.print(temp.value + " ");
                temp = temp.next;
            }
            System.out.println();
        }
    }

    // ---------- DOUBLE LINKED LIST ----------
    static class DoublyList {
        class Node {
            int value;
            Node prev, next;
            Node(int val) { value = val; }
        }
        Node start;

        void addFirst(int val) {
            Node n = new Node(val);
            if (start != null) start.prev = n;
            n.next = start;
            start = n;
        }

        void addLast(int val) {
            Node n = new Node(val);
            if (start == null) {
                start = n;
                return;
            }
            Node temp = start;
            while (temp.next != null) temp = temp.next;
            temp.next = n;
            n.prev = temp;
        }

        void addAtPos(int val, int pos) {
            if (pos <= 1 || start == null) {
                addFirst(val);
                return;
            }
            Node temp = start;
            Node n = new Node(val);
            for (int i = 1; i < pos - 1 && temp.next != null; i++)
                temp = temp.next;
            n.next = temp.next;
            if (temp.next != null) temp.next.prev = n;
            n.prev = temp;
            temp.next = n;
        }

        void remove(int val) {
            if (start == null) return;
            if (start.value == val) {
                start = start.next;
                if (start != null) start.prev = null;
                return;
            }
            Node t = start;
            while (t != null && t.value != val) t = t.next;
            if (t == null) return;
            if (t.next != null) t.next.prev = t.prev;
            if (t.prev != null) t.prev.next = t.next;
        }

        void sortAsc() {
            for (Node i = start; i != null; i = i.next)
                for (Node j = i.next; j != null; j = j.next)
                    if (i.value > j.value) {
                        int temp = i.value; i.value = j.value; j.value = temp;
                    }
        }

        void sortDesc() {
            for (Node i = start; i != null; i = i.next)
                for (Node j = i.next; j != null; j = j.next)
                    if (i.value < j.value) {
                        int temp = i.value; i.value = j.value; j.value = temp;
                    }
        }

        boolean find(int key) {
            Node t = start;
            while (t != null) {
                if (t.value == key) return true;
                t = t.next;
            }
            return false;
        }

        void show() {
            if (start == null) {
                System.out.println("List is empty");
                return;
            }
            Node t = start;
            System.out.print("List: ");
            while (t != null) {
                System.out.print(t.value + " ");
                t = t.next;
            }
            System.out.println();
        }
    }

    // ---------- CIRCULAR LINKED LIST ----------
    static class CircularList {
        class Node {
            int value;
            Node next;
            Node(int val) { value = val; }
        }
        Node head;

        void addFirst(int val) {
            Node n = new Node(val);
            if (head == null) {
                head = n;
                n.next = head;
                return;
            }
            Node temp = head;
            while (temp.next != head) temp = temp.next;
            temp.next = n;
            n.next = head;
            head = n;
        }

        void addLast(int val) {
            Node n = new Node(val);
            if (head == null) {
                head = n;
                n.next = head;
                return;
            }
            Node t = head;
            while (t.next != head) t = t.next;
            t.next = n;
            n.next = head;
        }

        void addAtPos(int val, int pos) {
            if (pos <= 1 || head == null) {
                addFirst(val);
                return;
            }
            Node n = new Node(val);
            Node t = head;
            for (int i = 1; i < pos - 1 && t.next != head; i++)
                t = t.next;
            n.next = t.next;
            t.next = n;
        }

        void remove(int val) {
            if (head == null) return;
            Node c = head, p = null;
            if (c.value == val && c.next == head) {
                head = null;
                return;
            }
            while (c.next != head && c.value != val) {
                p = c;
                c = c.next;
            }
            if (c.value == val) {
                if (c == head) {
                    Node last = head;
                    while (last.next != head) last = last.next;
                    head = head.next;
                    last.next = head;
                } else p.next = c.next;
            }
        }

        void sortAsc() {
            if (head == null) return;
            for (Node i = head; i.next != head; i = i.next)
                for (Node j = i.next; j != head; j = j.next)
                    if (i.value > j.value) {
                        int temp = i.value; i.value = j.value; j.value = temp;
                    }
        }

        void sortDesc() {
            if (head == null) return;
            for (Node i = head; i.next != head; i = i.next)
                for (Node j = i.next; j != head; j = j.next)
                    if (i.value < j.value) {
                        int temp = i.value; i.value = j.value; j.value = temp;
                    }
        }

        boolean find(int key) {
            if (head == null) return false;
            Node t = head;
            do {
                if (t.value == key) return true;
                t = t.next;
            } while (t != head);
            return false;
        }

        void show() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            Node t = head;
            System.out.print("List: ");
            do {
                System.out.print(t.value + " ");
                t = t.next;
            } while (t != head);
            System.out.println();
        }
    }

    // ---------- MAIN ----------
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyList s = new SinglyList();
        DoublyList d = new DoublyList();
        CircularList c = new CircularList();

        System.out.println("Select Linked List Type:");
        System.out.println("1. Single Linked List");
        System.out.println("2. Double Linked List");
        System.out.println("3. Circular Linked List");
        System.out.print("Enter choice: ");
        int type = sc.nextInt();

        System.out.print("How many values to insert initially? ");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " values:");
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            if (type == 1) s.addAtEnd(val);
            else if (type == 2) d.addLast(val);
            else c.addLast(val);
        }

        System.out.println("\nInitial List:");
        if (type == 1) s.show();
        else if (type == 2) d.show();
        else c.show();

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
                    System.out.print("Enter choice: ");
                    int where = sc.nextInt();
                    int pos = 1;
                    if (where == 2) {
                        System.out.print("Enter position: ");
                        pos = sc.nextInt();
                    }

                    if (type == 1) {
                        if (where == 1) s.addAtFirst(val);
                        else if (where == 2) s.addAtPos(val, pos);
                        else s.addAtEnd(val);
                        s.show();
                    } else if (type == 2) {
                        if (where == 1) d.addFirst(val);
                        else if (where == 2) d.addAtPos(val, pos);
                        else d.addLast(val);
                        d.show();
                    } else {
                        if (where == 1) c.addFirst(val);
                        else if (where == 2) c.addAtPos(val, pos);
                        else c.addLast(val);
                        c.show();
                    }
                }

                case 2 -> {
                    System.out.print("Enter value to delete: ");
                    int val = sc.nextInt();
                    if (type == 1) s.remove(val);
                    else if (type == 2) d.remove(val);
                    else c.remove(val);
                    System.out.println("After deletion:");
                    if (type == 1) s.show();
                    else if (type == 2) d.show();
                    else c.show();
                }

                case 3 -> {
                    if (type == 1) s.sortAsc();
                    else if (type == 2) d.sortAsc();
                    else c.sortAsc();
                    System.out.println("List sorted ascending:");
                    if (type == 1) s.show();
                    else if (type == 2) d.show();
                    else c.show();
                }

                case 4 -> {
                    if (type == 1) s.sortDesc();
                    else if (type == 2) d.sortDesc();
                    else c.sortDesc();
                    System.out.println("List sorted descending:");
                    if (type == 1) s.show();
                    else if (type == 2) d.show();
                    else c.show();
                }

                case 5 -> {
                    System.out.print("Enter value to search: ");
                    int val = sc.nextInt();
                    boolean found = (type == 1) ? s.find(val)
                                    : (type == 2) ? d.find(val)
                                    : c.find(val);
                    System.out.println(found ? "Value found!" : "Value not found.");
                }

                case 6 -> {
                    System.out.println("Current List:");
                    if (type == 1) s.show();
                    else if (type == 2) d.show();
                    else c.show();
                }
            }
        }

        System.out.println("\nProgram Ended. All operations performed successfully.");
        sc.close();
    }
}
