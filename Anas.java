import java.util.Scanner;

public class Anas {

    // ===== SINGLY LINKED LIST =====
    static class SinglyLinkedList {
        class NodeS {
            int data;
            NodeS next;

            NodeS(int d) {
                data = d;
            }
        }

        NodeS head;

        void insertStart(int data) {
            NodeS newNode = new NodeS(data);
            newNode.next = head;
            head = newNode;
        }

        void insertEnd(int data) {
            NodeS newNode = new NodeS(data);
            if (head == null) {
                head = newNode;
                return;
            }
            NodeS temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
        }

        void insertAtIndex(int index, int data) {
            if (index == 0) {
                insertStart(data);
                return;
            }
            NodeS temp = head;
            for (int i = 0; i < index - 1 && temp != null; i++)
                temp = temp.next;
            if (temp == null) {
                System.out.println("Index out of range");
                return;
            }
            NodeS newNode = new NodeS(data);
            newNode.next = temp.next;
            temp.next = newNode;
        }

        void deleteValue(int value) {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            
            // If head contains the value
            if (head.data == value) {
                System.out.println("Deleted: " + head.data);
                head = head.next;
                return;
            }
            
            NodeS temp = head;
            while (temp.next != null && temp.next.data != value) {
                temp = temp.next;
            }
            
            if (temp.next == null) {
                System.out.println("Value " + value + " not found in list");
            } else {
                System.out.println("Deleted: " + temp.next.data);
                temp.next = temp.next.next;
            }
        }

        void display() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            NodeS temp = head;
            System.out.print("Singly Linked List: ");
            while (temp != null) {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            }
            System.out.println("null");
        }

        void search(int key) {
            NodeS temp = head;
            int pos = 0;
            while (temp != null) {
                if (temp.data == key) {
                    System.out.println("Value " + key + " found at index " + pos);
                    return;
                }
                pos++;
                temp = temp.next;
            }
            System.out.println("Value not found.");
        }
    }

    // ===== DOUBLY LINKED LIST =====
    static class DoublyLinkedList {
        class NodeD {
            int data;
            NodeD prev, next;

            NodeD(int d) {
                data = d;
            }
        }

        NodeD head;

        void insertStart(int data) {
            NodeD newNode = new NodeD(data);
            if (head != null)
                head.prev = newNode;
            newNode.next = head;
            head = newNode;
        }

        void insertEnd(int data) {
            NodeD newNode = new NodeD(data);
            if (head == null) {
                head = newNode;
                return;
            }
            NodeD temp = head;
            while (temp.next != null)
                temp = temp.next;
            temp.next = newNode;
            newNode.prev = temp;
        }

        void insertAtIndex(int index, int data) {
            if (index == 0) {
                insertStart(data);
                return;
            }
            NodeD temp = head;
            for (int i = 0; i < index - 1 && temp != null; i++)
                temp = temp.next;
            if (temp == null) {
                System.out.println("Index out of range");
                return;
            }
            NodeD newNode = new NodeD(data);
            newNode.next = temp.next;
            if (temp.next != null)
                temp.next.prev = newNode;
            temp.next = newNode;
            newNode.prev = temp;
        }

        void deleteValue(int value) {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            
            // If head contains the value
            if (head.data == value) {
                System.out.println("Deleted: " + head.data);
                head = head.next;
                if (head != null)
                    head.prev = null;
                return;
            }
            
            NodeD temp = head;
            while (temp != null && temp.data != value) {
                temp = temp.next;
            }
            
            if (temp == null) {
                System.out.println("Value " + value + " not found in list");
            } else {
                System.out.println("Deleted: " + temp.data);
                if (temp.next != null)
                    temp.next.prev = temp.prev;
                if (temp.prev != null)
                    temp.prev.next = temp.next;
            }
        }

        void display() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            NodeD temp = head;
            System.out.print("Doubly Linked List: ");
            while (temp != null) {
                System.out.print(temp.data + " <-> ");
                temp = temp.next;
            }
            System.out.println("null");
        }
    }

    // ===== CIRCULAR LINKED LIST =====
    static class CircularLinkedList {
        class NodeC {
            int data;
            NodeC next;

            NodeC(int d) {
                data = d;
            }
        }

        NodeC head = null, tail = null;

        void insertStart(int data) {
            NodeC newNode = new NodeC(data);
            if (head == null) {
                head = tail = newNode;
                tail.next = head;
                return;
            }
            newNode.next = head;
            head = newNode;
            tail.next = head;
        }

        void insertEnd(int data) {
            NodeC newNode = new NodeC(data);
            if (head == null) {
                head = tail = newNode;
                tail.next = head;
                return;
            }
            tail.next = newNode;
            tail = newNode;
            tail.next = head;
        }

        void insertAtIndex(int index, int data) {
            if (index == 0) {
                insertStart(data);
                return;
            }
            NodeC temp = head;
            for (int i = 0; i < index - 1 && temp.next != head; i++)
                temp = temp.next;
            NodeC newNode = new NodeC(data);
            newNode.next = temp.next;
            temp.next = newNode;
            if (temp == tail)
                tail = newNode;
        }

        void deleteValue(int value) {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            
            // If head contains the value
            if (head.data == value) {
                System.out.println("Deleted: " + head.data);
                if (head == tail) {
                    head = tail = null;
                } else {
                    head = head.next;
                    tail.next = head;
                }
                return;
            }
            
            NodeC temp = head;
            while (temp.next != head && temp.next.data != value) {
                temp = temp.next;
            }
            
            if (temp.next == head) {
                System.out.println("Value " + value + " not found in list");
            } else {
                System.out.println("Deleted: " + temp.next.data);
                if (temp.next == tail) {
                    tail = temp;
                }
                temp.next = temp.next.next;
            }
        }

        void display() {
            if (head == null) {
                System.out.println("List is empty");
                return;
            }
            NodeC temp = head;
            System.out.print("Circular Linked List: ");
            do {
                System.out.print(temp.data + " -> ");
                temp = temp.next;
            } while (temp != head);
            System.out.println("(back to head)");
        }
    }

    // ===== STACK =====
    static class Stack {
        int top = -1;
        int[] arr = new int[100];

        void push(int data) {
            if (top == arr.length - 1) {
                System.out.println("Stack Overflow!");
            } else {
                arr[++top] = data;
            }
        }

        void pop() {
            if (top == -1) {
                System.out.println("Stack Underflow!");
            } else {
                System.out.println("Popped: " + arr[top--]);
            }
        }

        void display() {
            if (top == -1) {
                System.out.println("Stack is empty.");
            } else {
                System.out.print("Stack elements: ");
                for (int i = top; i >= 0; i--)
                    System.out.print(arr[i] + " ");
                System.out.println();
            }
        }

        void search(int key) {
            for (int i = top; i >= 0; i--) {
                if (arr[i] == key) {
                    System.out.println("Found " + key + " at position " + (top - i + 1) + " from top.");
                    return;
                }
            }
            System.out.println("Element not found in stack.");
        }
    }

    // ===== QUEUE =====
    static class Queue {
        int front = 0, rear = -1, size = 0;
        int[] arr = new int[100];

        void enqueue(int data) {
            if (size == arr.length) {
                System.out.println("Queue Overflow!");
            } else {
                arr[++rear] = data;
                size++;
            }
        }

        void dequeue() {
            if (size == 0) {
                System.out.println("Queue Underflow!");
            } else {
                System.out.println("Dequeued: " + arr[front]);
                front++;
                size--;
            }
        }

        void display() {
            if (size == 0) {
                System.out.println("Queue is empty.");
            } else {
                System.out.print("Queue elements: ");
                for (int i = front; i <= rear; i++)
                    System.out.print(arr[i] + " ");
                System.out.println();
            }
        }

        void search(int key) {
            for (int i = front; i <= rear; i++) {
                if (arr[i] == key) {
                    System.out.println("Found " + key + " at position " + (i - front + 1) + " from front.");
                    return;
                }
            }
            System.out.println("Element not found in queue.");
        }
    }

    // ===== MAIN PROGRAM =====
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        SinglyLinkedList sList = new SinglyLinkedList();
        DoublyLinkedList dList = new DoublyLinkedList();
        CircularLinkedList cList = new CircularLinkedList();
        Stack stack = new Stack();
        Queue queue = new Queue();

        while (true) {
            System.out.println("\n========== MAIN MENU ==========");
            System.out.println("1. Singly Linked List");
            System.out.println("2. Doubly Linked List");
            System.out.println("3. Circular Linked List");
            System.out.println("4. Stack");
            System.out.println("5. Queue");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            if (choice == 6)
                break;

            if (choice == 1) {
                while (true) {
                    System.out.println("\n--- Singly Linked List ---");
                    System.out.println("1. Insert at Start");
                    System.out.println("2. Insert at End");
                    System.out.println("3. Insert at Specific Index");
                    System.out.println("4. Delete Value");
                    System.out.println("5. Search");
                    System.out.println("6. Display");
                    System.out.println("7. Back");
                    System.out.print("Enter choice: ");
                    int op = sc.nextInt();

                    if (op == 7)
                        break;
                    if (op == 1) {
                        System.out.print("How many values to insert at start: ");
                        int n = sc.nextInt();
                        System.out.println("Enter " + n + " values:");
                        for (int i = 0; i < n; i++)
                            sList.insertStart(sc.nextInt());
                    } else if (op == 2) {
                        System.out.print("How many values to insert at end: ");
                        int n = sc.nextInt();
                        System.out.println("Enter " + n + " values:");
                        for (int i = 0; i < n; i++)
                            sList.insertEnd(sc.nextInt());
                    } else if (op == 3) {
                        System.out.print("How many values to insert: ");
                        int n = sc.nextInt();
                        for (int i = 0; i < n; i++) {
                            System.out.print("Enter index and value: ");
                            sList.insertAtIndex(sc.nextInt(), sc.nextInt());
                        }
                    } else if (op == 4) {
                        System.out.print("Enter value to delete: ");
                        sList.deleteValue(sc.nextInt());
                    } else if (op == 5) {
                        System.out.print("Enter value to search: ");
                        sList.search(sc.nextInt());
                    } else if (op == 6)
                        sList.display();
                    else
                        System.out.println("Invalid option");
                }
            }

            else if (choice == 2) {
                while (true) {
                    System.out.println("\n--- Doubly Linked List ---");
                    System.out.println("1. Insert at Start");
                    System.out.println("2. Insert at End");
                    System.out.println("3. Insert at Specific Index");
                    System.out.println("4. Delete Value");
                    System.out.println("5. Display");
                    System.out.println("6. Back");
                    System.out.print("Enter choice: ");
                    int op = sc.nextInt();

                    if (op == 6)
                        break;
                    if (op == 1) {
                        System.out.print("How many values to insert at start: ");
                        int n = sc.nextInt();
                        System.out.println("Enter " + n + " values:");
                        for (int i = 0; i < n; i++)
                            dList.insertStart(sc.nextInt());
                    } else if (op == 2) {
                        System.out.print("How many values to insert at end: ");
                        int n = sc.nextInt();
                        System.out.println("Enter " + n + " values:");
                        for (int i = 0; i < n; i++)
                            dList.insertEnd(sc.nextInt());
                    } else if (op == 3) {
                        System.out.print("How many values to insert: ");
                        int n = sc.nextInt();
                        for (int i = 0; i < n; i++) {
                            System.out.print("Enter index and value: ");
                            dList.insertAtIndex(sc.nextInt(), sc.nextInt());
                        }
                    } else if (op == 4) {
                        System.out.print("Enter value to delete: ");
                        dList.deleteValue(sc.nextInt());
                    } else if (op == 5)
                        dList.display();
                    else
                        System.out.println("Invalid option");
                }
            }

            else if (choice == 3) {
                while (true) {
                    System.out.println("\n--- Circular Linked List ---");
                    System.out.println("1. Insert at Start");
                    System.out.println("2. Insert at End");
                    System.out.println("3. Insert at Specific Index");
                    System.out.println("4. Delete Value");
                    System.out.println("5. Display");
                    System.out.println("6. Back");
                    System.out.print("Enter choice: ");
                    int op = sc.nextInt();

                    if (op == 6)
                        break;
                    if (op == 1) {
                        System.out.print("How many values to insert at start: ");
                        int n = sc.nextInt();
                        System.out.println("Enter " + n + " values:");
                        for (int i = 0; i < n; i++)
                            cList.insertStart(sc.nextInt());
                    } else if (op == 2) {
                        System.out.print("How many values to insert at end: ");
                        int n = sc.nextInt();
                        System.out.println("Enter " + n + " values:");
                        for (int i = 0; i < n; i++)
                            cList.insertEnd(sc.nextInt());
                    } else if (op == 3) {
                        System.out.print("How many values to insert: ");
                        int n = sc.nextInt();
                        for (int i = 0; i < n; i++) {
                            System.out.print("Enter index and value: ");
                            cList.insertAtIndex(sc.nextInt(), sc.nextInt());
                        }
                    } else if (op == 4) {
                        System.out.print("Enter value to delete: ");
                        cList.deleteValue(sc.nextInt());
                    } else if (op == 5)
                        cList.display();
                    else
                        System.out.println("Invalid option");
                }
            }

            else if (choice == 4) {
                while (true) {
                    System.out.println("\n--- STACK ---");
                    System.out.println("1. Push multiple");
                    System.out.println("2. Pop");
                    System.out.println("3. Display");
                    System.out.println("4. Search");
                    System.out.println("5. Back");
                    System.out.print("Enter choice: ");
                    int op = sc.nextInt();

                    if (op == 5)
                        break;
                    if (op == 1) {
                        System.out.print("How many values to push: ");
                        int n = sc.nextInt();
                        System.out.println("Enter " + n + " values:");
                        for (int i = 0; i < n; i++)
                            stack.push(sc.nextInt());
                    } else if (op == 2)
                        stack.pop();
                    else if (op == 3)
                        stack.display();
                    else if (op == 4) {
                        System.out.print("Enter value to search: ");
                        stack.search(sc.nextInt());
                    } else
                        System.out.println("Invalid option");
                }
            }

            else if (choice == 5) {
                while (true) {
                    System.out.println("\n--- QUEUE ---");
                    System.out.println("1. Enqueue multiple");
                    System.out.println("2. Dequeue");
                    System.out.println("3. Display");
                    System.out.println("4. Search");
                    System.out.println("5. Back");
                    System.out.print("Enter choice: ");
                    int op = sc.nextInt();

                    if (op == 5)
                        break;
                    if (op == 1) {
                        System.out.print("How many values to enqueue: ");
                        int n = sc.nextInt();
                        System.out.println("Enter " + n + " values:");
                        for (int i = 0; i < n; i++)
                            queue.enqueue(sc.nextInt());
                    } else if (op == 2)
                        queue.dequeue();
                    else if (op == 3)
                        queue.display();
                    else if (op == 4) {
                        System.out.print("Enter value to search: ");
                        queue.search(sc.nextInt());
                    } else
                        System.out.println("Invalid option");
                }
            }

            else {
                System.out.println("Invalid choice!");
            }
        }
        sc.close();
        System.out.println("\nProgram ended successfully ✅");
    }
}