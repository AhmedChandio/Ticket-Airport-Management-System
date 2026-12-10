

import java.util.Scanner;
import java.time.LocalDate;

// ============================================================
// ==================== DOMAIN CLASSES ========================
// ============================================================

class Flight {
    int flightNo;
    String source;
    String destination;
    String departureTime;
    double price;
    int capacity;

    Flight(int flightNo, String source, String destination,
           String departureTime, double price, int capacity) {
        this.flightNo = flightNo;
        this.source = source;
        this.destination = destination;
        this.departureTime = departureTime;
        this.price = price;
        this.capacity = capacity;
    }

    void displayRecord() {
        System.out.println(
            "[ Flight No = " + flightNo +
            ", From = " + source +
            ", To = " + destination +
            ", Time = " + departureTime +
            ", Price = " + price +
            ", Capacity = " + capacity + " ]");
    }
}

class Passenger {
    int passengerId;
    String name;
    String passportNo;
    int priority;   // 1=Emergency, 2=First, 3=Business, 4=Economy

    Passenger(int passengerId, String name, String passportNo, int priority) {
        this.passengerId = passengerId;
        this.name = name;
        this.passportNo = passportNo;
        this.priority = priority;
    }

    void displayRecord() {
        System.out.println(
            "[ Passenger ID = " + passengerId +
            ", Name = " + name +
            ", Passport = " + passportNo +
            ", Priority = " + priority + " ]");
    }
}

class Ticket {
    int ticketId;
    int flightNo;
    int passengerId;
    String bookingDate;
    int seatNo;

    Ticket(int ticketId, int flightNo, int passengerId,
           String bookingDate, int seatNo) {
        this.ticketId = ticketId;
        this.flightNo = flightNo;
        this.passengerId = passengerId;
        this.bookingDate = bookingDate;
        this.seatNo = seatNo;
    }

    void displayRecord() {
        System.out.println(
            "[ Ticket ID = " + ticketId +
            ", Flight No = " + flightNo +
            ", Passenger ID = " + passengerId +
            ", Date = " + bookingDate +
            ", Seat = " + seatNo + " ]");
    }
}

// ============================================================
// ============== 1) SINGLY LINKED LIST (Flights) =============
// ============================================================

class FlightLinkedList {
    static class Node {
        Flight data;
        Node next;
        Node(Flight data) { this.data = data; this.next = null; }
    }

    Node head;
    FlightLinkedList() { this.head = null; }

    void addBack(Flight f) {
        Node newNode = new Node(f);
        if (head == null) { head = newNode; return; }
        Node current = head;
        while (current.next != null) current = current.next;
        current.next = newNode;
    }

    void searchByDestination(String dest) {
        Node current = head;
        boolean found = false;
        while (current != null) {
            if (current.data.destination.equalsIgnoreCase(dest)) {
                current.data.displayRecord();
                found = true;
            }
            current = current.next;
        }
        if (!found) System.out.println("No flights to " + dest);
    }

    void displayList() {
        if (head == null) { System.out.println("Flight list is Empty."); return; }
        Node current = head;
        while (current != null) {
            current.data.displayRecord();
            current = current.next;
        }
        System.out.println("-------------------------");
    }

    Flight[] toArray() {
        int n = 0;
        Node c = head;
        while (c != null) { n++; c = c.next; }
        Flight[] arr = new Flight[n];
        c = head;
        int i = 0;
        while (c != null) { arr[i++] = c.data; c = c.next; }
        return arr;
    }
}

// ============================================================
// ============ 2) BST (Flight index by flightNo) =============
// ============================================================

class FlightBST {
    static class Node {
        Flight data;
        Node left, right;
        Node(Flight data) { this.data = data; this.left = null; this.right = null; }
    }

    Node root;
    FlightBST() { this.root = null; }

    void insert(Flight f) { root = insertRec(root, f); }

    private Node insertRec(Node node, Flight f) {
        if (node == null) return new Node(f);
        if (f.flightNo < node.data.flightNo)
            node.left = insertRec(node.left, f);
        else if (f.flightNo > node.data.flightNo)
            node.right = insertRec(node.right, f);
        return node;
    }

    Flight search(int flightNo) {
        Node c = root;
        while (c != null) {
            if (flightNo == c.data.flightNo) return c.data;
            if (flightNo < c.data.flightNo) c = c.left;
            else c = c.right;
        }
        return null;
    }
}

// ============================================================
// ===== 3) DOUBLY LINKED LIST WITH TAIL (Passengers) =========
// ============================================================

class PassengerDoublyList {
    static class Node {
        Passenger data;
        Node next, prev;
        Node(Passenger data) { this.data = data; this.next = null; this.prev = null; }
    }

    Node head, tail;
    PassengerDoublyList() { this.head = null; this.tail = null; }

    void addBack(Passenger p) {
        Node newNode = new Node(p);
        if (head == null) { head = tail = newNode; return; }
        tail.next = newNode;
        newNode.prev = tail;
        tail = newNode;
    }

    boolean deleteById(int id) {
        Node c = head;
        while (c != null) {
            if (c.data.passengerId == id) {
                if (c.prev != null) c.prev.next = c.next;
                else head = c.next;
                if (c.next != null) c.next.prev = c.prev;
                else tail = c.prev;
                return true;
            }
            c = c.next;
        }
        return false;
    }

    boolean updateById(int id, String name, String passport, int priority) {
        Node c = head;
        while (c != null) {
            if (c.data.passengerId == id) {
                c.data.name = name;
                c.data.passportNo = passport;
                c.data.priority = priority;
                return true;
            }
            c = c.next;
        }
        return false;
    }

    void searchByName(String name) {
        Node c = head;
        boolean found = false;
        while (c != null) {
            if (c.data.name.equalsIgnoreCase(name)) {
                c.data.displayRecord();
                found = true;
            }
            c = c.next;
        }
        if (!found) System.out.println("No passenger named " + name);
    }

    void displayList() {
        if (head == null) { System.out.println("Passenger list is Empty."); return; }
        Node c = head;
        while (c != null) { c.data.displayRecord(); c = c.next; }
        System.out.println("-------------------------");
    }

    void displayLastN(int n) {
        if (tail == null) { System.out.println("Passenger list is Empty."); return; }
        Node c = tail;
        int count = 0;
        while (c != null && count < n) {
            c.data.displayRecord();
            c = c.prev;
            count++;
        }
        System.out.println("-------------------------");
    }

    Passenger[] toArray() {
        int n = 0;
        Node c = head;
        while (c != null) { n++; c = c.next; }
        Passenger[] arr = new Passenger[n];
        c = head;
        int i = 0;
        while (c != null) { arr[i++] = c.data; c = c.next; }
        return arr;
    }
}

// ============================================================
// ============ 4) AVL TREE (Passenger index by id) ===========
// ============================================================

class PassengerAVL {
    static class Node {
        Passenger data;
        int height;
        Node left, right;
        Node(Passenger data) {
            this.data = data;
            this.height = 1;
            this.left = null;
            this.right = null;
        }
    }

    Node root;
    PassengerAVL() { this.root = null; }

    private int height(Node n) { return n == null ? 0 : n.height; }
    private void updateHeight(Node n) {
        if (n != null) n.height = 1 + Math.max(height(n.left), height(n.right));
    }
    private int balanceFactor(Node n) {
        return n == null ? 0 : height(n.left) - height(n.right);
    }

    private Node rotateRight(Node y) {
        Node x = y.left;
        Node T2 = x.right;
        x.right = y;
        y.left = T2;
        updateHeight(y); updateHeight(x);
        return x;
    }

    private Node rotateLeft(Node x) {
        Node y = x.right;
        Node T2 = y.left;
        y.left = x;
        x.right = T2;
        updateHeight(x); updateHeight(y);
        return y;
    }

    void insert(Passenger p) { root = insertRec(root, p); }

    private Node insertRec(Node node, Passenger p) {
        if (node == null) return new Node(p);
        if (p.passengerId < node.data.passengerId)
            node.left = insertRec(node.left, p);
        else if (p.passengerId > node.data.passengerId)
            node.right = insertRec(node.right, p);
        else return node;

        updateHeight(node);
        int bf = balanceFactor(node);

        if (bf > 1 && p.passengerId < node.left.data.passengerId) return rotateRight(node);
        if (bf < -1 && p.passengerId > node.right.data.passengerId) return rotateLeft(node);
        if (bf > 1 && p.passengerId > node.left.data.passengerId) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (bf < -1 && p.passengerId < node.right.data.passengerId) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }

    Passenger search(int id) {
        Node c = root;
        while (c != null) {
            if (id == c.data.passengerId) return c.data;
            if (id < c.data.passengerId) c = c.left;
            else c = c.right;
        }
        return null;
    }

    boolean delete(int id) {
        if (search(id) == null) return false;
        root = deleteRec(root, id);
        return true;
    }

    private Node deleteRec(Node node, int id) {
        if (node == null) return null;
        if (id < node.data.passengerId) node.left = deleteRec(node.left, id);
        else if (id > node.data.passengerId) node.right = deleteRec(node.right, id);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node succ = node.right;
            while (succ.left != null) succ = succ.left;
            node.data = succ.data;
            node.right = deleteRec(node.right, succ.data.passengerId);
        }
        updateHeight(node);
        int bf = balanceFactor(node);
        if (bf > 1 && balanceFactor(node.left) >= 0) return rotateRight(node);
        if (bf > 1 && balanceFactor(node.left) < 0) {
            node.left = rotateLeft(node.left);
            return rotateRight(node);
        }
        if (bf < -1 && balanceFactor(node.right) <= 0) return rotateLeft(node);
        if (bf < -1 && balanceFactor(node.right) > 0) {
            node.right = rotateRight(node.right);
            return rotateLeft(node);
        }
        return node;
    }
}

// ============================================================
// ==== 5) CIRCULAR LINKED LIST WITH TAIL (Tickets storage) ===
// ============================================================

class TicketCircularList {
    static class Node {
        Ticket data;
        Node next;
        Node(Ticket data) { this.data = data; this.next = null; }
    }

    Node head, tail;
    TicketCircularList() { this.head = null; this.tail = null; }

    void addBack(Ticket t) {
        Node newNode = new Node(t);
        if (head == null) {
            head = newNode;
            newNode.next = head;
            tail = newNode;
            return;
        }
        tail.next = newNode;
        tail = newNode;
        newNode.next = head;
    }

    boolean deleteById(int ticketId) {
        if (head == null) return false;
        if (head == tail) {
            if (head.data.ticketId == ticketId) { head = tail = null; return true; }
            return false;
        }
        if (head.data.ticketId == ticketId) {
            head = head.next;
            tail.next = head;
            return true;
        }
        Node current = head;
        while (current.next != head) {
            if (current.next.data.ticketId == ticketId) {
                if (current.next == tail) tail = current;
                current.next = current.next.next;
                return true;
            }
            current = current.next;
        }
        return false;
    }

    boolean updateById(int ticketId, int flightNo, int passengerId,
                       String date, int seatNo) {
        if (head == null) return false;
        Node c = head;
        do {
            if (c.data.ticketId == ticketId) {
                c.data.flightNo = flightNo;
                c.data.passengerId = passengerId;
                c.data.bookingDate = date;
                c.data.seatNo = seatNo;
                return true;
            }
            c = c.next;
        } while (c != head);
        return false;
    }

    void displayList() {
        if (head == null) { System.out.println("Ticket list is Empty."); return; }
        Node c = head;
        do { c.data.displayRecord(); c = c.next; } while (c != head);
        System.out.println("-------------------------");
    }

    Ticket[] toArray() {
        if (head == null) return new Ticket[0];
        int n = 0;
        Node c = head;
        do { n++; c = c.next; } while (c != head);
        Ticket[] arr = new Ticket[n];
        c = head;
        int i = 0;
        do { arr[i++] = c.data; c = c.next; } while (c != head);
        return arr;
    }
}

// ============================================================
// ============ 6) BST (Ticket index by ticketId) =============
// ============================================================

class TicketBST {
    static class Node {
        Ticket data;
        Node left, right;
        Node(Ticket data) { this.data = data; this.left = null; this.right = null; }
    }

    Node root;
    TicketBST() { this.root = null; }

    void insert(Ticket t) { root = insertRec(root, t); }

    private Node insertRec(Node node, Ticket t) {
        if (node == null) return new Node(t);
        if (t.ticketId < node.data.ticketId) node.left = insertRec(node.left, t);
        else if (t.ticketId > node.data.ticketId) node.right = insertRec(node.right, t);
        return node;
    }

    Ticket search(int ticketId) {
        Node c = root;
        while (c != null) {
            if (ticketId == c.data.ticketId) return c.data;
            if (ticketId < c.data.ticketId) c = c.left;
            else c = c.right;
        }
        return null;
    }

    boolean delete(int ticketId) {
        if (search(ticketId) == null) return false;
        root = deleteRec(root, ticketId);
        return true;
    }

    private Node deleteRec(Node node, int ticketId) {
        if (node == null) return null;
        if (ticketId < node.data.ticketId) node.left = deleteRec(node.left, ticketId);
        else if (ticketId > node.data.ticketId) node.right = deleteRec(node.right, ticketId);
        else {
            if (node.left == null) return node.right;
            if (node.right == null) return node.left;
            Node succ = node.right;
            while (succ.left != null) succ = succ.left;
            node.data = succ.data;
            node.right = deleteRec(node.right, succ.data.ticketId);
        }
        return node;
    }
}

// ============================================================
// ===== 7) CIRCULAR ARRAY QUEUE (Seat allocation per flight) =
// ============================================================

class SeatCircularQueue {
    int[] seats;
    int capacity, size, front, rear;

    SeatCircularQueue(int capacity) {
        this.capacity = capacity;
        this.seats = new int[capacity];
        for (int i = 0; i < capacity; i++) seats[i] = i + 1;
        this.size = capacity;
        this.front = 0;
        this.rear = 0;
    }

    boolean isEmpty() { return size == 0; }
    boolean isFull()  { return size == capacity; }
    int getSize()     { return size; }

    int allocate() {
        if (isEmpty()) return -1;
        int seat = seats[front];
        front = (front + 1) % capacity;
        size--;
        return seat;
    }

    boolean free(int seatNo) {
        if (isFull()) return false;
        seats[rear] = seatNo;
        rear = (rear + 1) % capacity;
        size++;
        return true;
    }

    void displaySeats() {
        System.out.print("Available seats: ");
        for (int i = 0; i < size; i++)
            System.out.print(seats[(front + i) % capacity] + " ");
        System.out.println("(count=" + size + "/" + capacity + ")");
    }
}

// ============================================================
// ===== 8) LINEAR ARRAY QUEUE (Seat-number history trail) ====
// ============================================================

class SeatHistoryQueue {
    int[] data;
    int capacity, front, back, size;

    SeatHistoryQueue(int capacity) {
        this.capacity = capacity;
        this.data = new int[capacity];
        this.front = -1;
        this.back = -1;
        this.size = 0;
    }

    boolean isFull()  { return back == capacity - 1; }
    boolean isEmpty() { return front == -1; }

    void enqueue(int seatNo) {
        if (isFull()) return;
        back++;
        data[back] = seatNo;
        if (front == -1) front = 0;
        size++;
    }

    int dequeue() {
        if (isEmpty()) return -1;
        int v = data[front];
        data[front] = 0;
        front++;
        if (front > back) { front = -1; back = -1; }
        size--;
        return v;
    }

    void displayHistory() {
        if (isEmpty()) { System.out.println("Seat history is Empty."); return; }
        System.out.print("Seat history: ");
        for (int i = front; i <= back; i++) System.out.print(data[i] + " ");
        System.out.println();
    }
}

// ============================================================
// ============ 9) LINKED QUEUE (Standard Waitlist) ===========
// ============================================================

class WaitlistQueue {
    static class Node {
        Passenger data;
        Node next;
        Node(Passenger data) { this.data = data; this.next = null; }
    }

    Node front, back;
    int count;
    WaitlistQueue() { this.front = null; this.back = null; this.count = 0; }

    boolean isEmpty() { return front == null; }
    int size()        { return count; }

    void enqueue(Passenger p) {
        Node newNode = new Node(p);
        if (front == null) front = back = newNode;
        else { back.next = newNode; back = newNode; }
        count++;
    }

    Passenger dequeue() {
        if (front == null) return null;
        Passenger p = front.data;
        front = front.next;
        if (front == null) back = null;
        count--;
        return p;
    }

    void displayQueue() {
        if (front == null) { System.out.println("Waitlist is Empty."); return; }
        Node c = front;
        while (c != null) { c.data.displayRecord(); c = c.next; }
        System.out.println("-------------------------");
    }
}

// ============================================================
// == 10) PRIORITY QUEUE - UNSORTED LL (Overflow waitlist) ====
// ============================================================

class OverflowPQUnsorted {
    static class Node {
        Passenger data;
        Node next;
        Node(Passenger data) { this.data = data; this.next = null; }
    }

    Node front, back;
    int count;
    OverflowPQUnsorted() { this.front = null; this.back = null; this.count = 0; }

    boolean isEmpty() { return front == null; }
    int size()        { return count; }

    void insert(Passenger p) {
        Node newNode = new Node(p);
        if (front == null) front = back = newNode;
        else { back.next = newNode; back = newNode; }
        count++;
    }

    Passenger extractMin() {
        if (front == null) return null;
        Node cur = front;
        Node prevMin = null;
        Node minNode = front;
        Node prev = null;
        while (cur != null) {
            if (cur.data.priority < minNode.data.priority ||
                (cur.data.priority == minNode.data.priority &&
                 cur.data.passengerId < minNode.data.passengerId)) {
                minNode = cur;
                prevMin = prev;
            }
            prev = cur;
            cur = cur.next;
        }
        if (minNode == front) {
            front = front.next;
            if (front == null) back = null;
        } else {
            prevMin.next = minNode.next;
            if (minNode == back) back = prevMin;
        }
        count--;
        return minNode.data;
    }

    void displayQueue() {
        if (front == null) { System.out.println("Overflow waitlist is Empty."); return; }
        Node c = front;
        while (c != null) { c.data.displayRecord(); c = c.next; }
        System.out.println("-------------------------");
    }
}

// ============================================================
// == 11) PRIORITY QUEUE - SORTED LL (VIP waitlist) ===========
// ============================================================

class VIPPQSorted {
    static class Node {
        Passenger data;
        Node next;
        Node(Passenger data) { this.data = data; this.next = null; }
    }

    Node front, back;
    int count;
    VIPPQSorted() { this.front = null; this.back = null; this.count = 0; }

    boolean isEmpty() { return front == null; }
    int size()        { return count; }

    void insert(Passenger p) {
        Node newNode = new Node(p);
        count++;
        if (front == null) { front = back = newNode; return; }
        if (p.priority < front.data.priority ||
            (p.priority == front.data.priority &&
             p.passengerId < front.data.passengerId)) {
            newNode.next = front;
            front = newNode;
            return;
        }
        Node cur = front;
        while (cur.next != null &&
              (cur.next.data.priority < p.priority ||
               (cur.next.data.priority == p.priority &&
                cur.next.data.passengerId <= p.passengerId))) {
            cur = cur.next;
        }
        newNode.next = cur.next;
        cur.next = newNode;
        if (newNode.next == null) back = newNode;
    }

    Passenger extractMin() {
        if (front == null) return null;
        Passenger p = front.data;
        front = front.next;
        if (front == null) back = null;
        count--;
        return p;
    }

    void displayQueue() {
        if (front == null) { System.out.println("VIP waitlist is Empty."); return; }
        Node c = front;
        while (c != null) { c.data.displayRecord(); c = c.next; }
        System.out.println("-------------------------");
    }
}

// ============================================================
// ======= 12) MIN HEAP (Boarding priority by priority) =======
// ============================================================

class BoardingMinHeap {
    Passenger[] heap;
    int capacity, size;

    BoardingMinHeap(int capacity) {
        this.capacity = capacity;
        this.heap = new Passenger[capacity];
        this.size = 0;
    }

    boolean isEmpty() { return size == 0; }
    int getSize()     { return size; }

    void insert(Passenger p) {
        if (size == capacity) { System.out.println("Boarding heap is Full."); return; }
        heap[size] = p;
        int current = size;
        size++;
        shiftUp(current);
    }

    private void shiftUp(int index) {
        int current = index;
        while (current > 0) {
            int parent = (current - 1) / 2;
            if (compare(heap[current], heap[parent]) < 0) {
                Passenger temp = heap[current];
                heap[current] = heap[parent];
                heap[parent] = temp;
                current = parent;
            } else break;
        }
    }

    Passenger deleteMin() {
        if (size == 0) return null;
        Passenger min = heap[0];
        heap[0] = heap[size - 1];
        size--;
        shiftDown(0);
        return min;
    }

    private void shiftDown(int index) {
        while (true) {
            int smallest = index;
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            if (left < size && compare(heap[left], heap[smallest]) < 0) smallest = left;
            if (right < size && compare(heap[right], heap[smallest]) < 0) smallest = right;
            if (smallest != index) {
                Passenger temp = heap[index];
                heap[index] = heap[smallest];
                heap[smallest] = temp;
                index = smallest;
            } else break;
        }
    }

    private int compare(Passenger a, Passenger b) {
        if (a.priority != b.priority) return a.priority - b.priority;
        return a.passengerId - b.passengerId;
    }

    void displayHeap() {
        if (size == 0) { System.out.println("Boarding heap is Empty."); return; }
        for (int i = 0; i < size; i++) heap[i].displayRecord();
        System.out.println("-------------------------");
    }
}

// ============================================================
// ============ 13) SORTING UTILITIES =========================
// ============================================================

class SortUtil {

    static void mergeSortFlightsByTime(Flight[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSortFlightsByTime(arr, l, m);
            mergeSortFlightsByTime(arr, m + 1, r);
            mergeFlightsByTime(arr, l, m, r);
        }
    }

    private static void mergeFlightsByTime(Flight[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        Flight[] L = new Flight[n1], R = new Flight[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i].departureTime.compareTo(R[j].departureTime) <= 0) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static void quickSortFlightsByPrice(Flight[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionFlights(arr, low, high);
            quickSortFlightsByPrice(arr, low, pi - 1);
            quickSortFlightsByPrice(arr, pi + 1, high);
        }
    }

    private static int partitionFlights(Flight[] arr, int low, int high) {
        double pivot = arr[high].price;
        int i = low - 1;
        for (int j = low; j <= high - 1; j++) {
            if (arr[j].price < pivot) {
                i++;
                Flight temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        Flight temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    static void mergeSortPassengersByName(Passenger[] arr, int l, int r) {
        if (l < r) {
            int m = l + (r - l) / 2;
            mergeSortPassengersByName(arr, l, m);
            mergeSortPassengersByName(arr, m + 1, r);
            mergePassengersByName(arr, l, m, r);
        }
    }

    private static void mergePassengersByName(Passenger[] arr, int l, int m, int r) {
        int n1 = m - l + 1, n2 = r - m;
        Passenger[] L = new Passenger[n1], R = new Passenger[n2];
        for (int i = 0; i < n1; i++) L[i] = arr[l + i];
        for (int j = 0; j < n2; j++) R[j] = arr[m + 1 + j];
        int i = 0, j = 0, k = l;
        while (i < n1 && j < n2) {
            if (L[i].name.compareToIgnoreCase(R[j].name) <= 0) arr[k++] = L[i++];
            else arr[k++] = R[j++];
        }
        while (i < n1) arr[k++] = L[i++];
        while (j < n2) arr[k++] = R[j++];
    }

    static void quickSortPassengersById(Passenger[] arr, int low, int high) {
        if (low < high) {
            int pi = partitionPassengers(arr, low, high);
            quickSortPassengersById(arr, low, pi - 1);
            quickSortPassengersById(arr, pi + 1, high);
        }
    }

    private static int partitionPassengers(Passenger[] arr, int low, int high) {
        int pivot = arr[high].passengerId;
        int i = low - 1;
        for (int j = low; j <= high - 1; j++) {
            if (arr[j].passengerId < pivot) {
                i++;
                Passenger temp = arr[i]; arr[i] = arr[j]; arr[j] = temp;
            }
        }
        Passenger temp = arr[i + 1]; arr[i + 1] = arr[high]; arr[high] = temp;
        return i + 1;
    }

    static void insertionSortTicketsByDate(Ticket[] arr) {
        int n = arr.length;
        for (int i = 1; i < n; i++) {
            Ticket key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].bookingDate.compareTo(key.bookingDate) > 0) {
                arr[j + 1] = arr[j];
                j = j - 1;
            }
            arr[j + 1] = key;
        }
    }
}

// ============================================================
// ============ 14) MAIN CONTROLLER (AirportSystem) ===========
// ============================================================

public class AirportTicketManagementSystem {

    // Storage
    FlightLinkedList flightList;
    PassengerDoublyList passengerList;
    TicketCircularList ticketList;

    // Indexes
    FlightBST flightBST;
    PassengerAVL passengerAVL;
    TicketBST ticketBST;

    // Per-flight structures
    SeatCircularQueue[] seatQueues;
    SeatHistoryQueue[] seatHistory;
    WaitlistQueue[] waitlists;
    VIPPQSorted[] vipWaitlists;
    OverflowPQUnsorted[] overflowWaitlists;
    int[] flightNoIndex;
    int flightNoCount;

    // Boarding heap
    BoardingMinHeap boardingHeap;

    // ID counters
    int nextTicketId;
    int nextPassengerId;

    Scanner sc;

    AirportTicketManagementSystem(int maxFlights, Scanner sc) {
        flightList = new FlightLinkedList();
        passengerList = new PassengerDoublyList();
        ticketList = new TicketCircularList();

        flightBST = new FlightBST();
        passengerAVL = new PassengerAVL();
        ticketBST = new TicketBST();

        seatQueues = new SeatCircularQueue[maxFlights];
        seatHistory = new SeatHistoryQueue[maxFlights];
        waitlists = new WaitlistQueue[maxFlights];
        vipWaitlists = new VIPPQSorted[maxFlights];
        overflowWaitlists = new OverflowPQUnsorted[maxFlights];
        flightNoIndex = new int[maxFlights];
        flightNoCount = 0;

        boardingHeap = new BoardingMinHeap(1000);

        nextTicketId = 1;
        nextPassengerId = 1;
        this.sc = sc;
    }

    // ---------------- FLIGHT PRE-LOAD (read-only reference) ----------------

    void preloadFlights() {
        Flight[] data = {
            new Flight(101, "Lahore",   "Karachi",  "08:00", 15000.0, 3),
            new Flight(102, "Lahore",   "Islamabad","10:30",  9000.0, 3),
            new Flight(103, "Karachi",  "Dubai",    "14:00", 45000.0, 2),
            new Flight(104, "Islamabad","Dubai",    "18:15", 40000.0, 2),
            new Flight(105, "Lahore",   "Skardu",   "06:00", 20000.0, 4),
            new Flight(106, "Karachi",  "Islamabad","09:15", 12000.0, 3)
        };
        for (Flight f : data) registerFlight(f);
        System.out.println("Pre-loaded " + data.length + " flights into system.");
    }

    private void registerFlight(Flight f) {
        flightList.addBack(f);
        flightBST.insert(f);
        int idx = flightNoCount++;
        flightNoIndex[idx] = f.flightNo;
        seatQueues[idx] = new SeatCircularQueue(f.capacity);
        seatHistory[idx] = new SeatHistoryQueue(f.capacity * 2);
        waitlists[idx] = new WaitlistQueue();
        vipWaitlists[idx] = new VIPPQSorted();
        overflowWaitlists[idx] = new OverflowPQUnsorted();
    }

    int getFlightIndex(int flightNo) {
        for (int i = 0; i < flightNoCount; i++)
            if (flightNoIndex[i] == flightNo) return i;
        return -1;
    }

    // ---------------- PASSENGER (user-managed) ----------------

    int addPassenger(String name, String passport, int priority) {
        Passenger p = new Passenger(nextPassengerId++, name, passport, priority);
        passengerList.addBack(p);
        passengerAVL.insert(p);
        System.out.println("Passenger registered: ID = " + p.passengerId);
        return p.passengerId;
    }

    void deletePassenger(int id) {
        if (passengerAVL.search(id) == null) {
            System.out.println("Passenger " + id + " not found.");
            return;
        }
        passengerList.deleteById(id);
        passengerAVL.delete(id);
        System.out.println("Passenger deleted: " + id);
    }

    void updatePassenger(int id) {
        Passenger p = passengerAVL.search(id);
        if (p == null) { System.out.println("Passenger " + id + " not found."); return; }

        System.out.print("New name (Enter to keep '" + p.name + "'): ");
        String name = sc.nextLine().trim();
        if (name.isEmpty()) name = p.name;

        System.out.print("New passport (Enter to keep '" + p.passportNo + "'): ");
        String passport = sc.nextLine().trim();
        if (passport.isEmpty()) passport = p.passportNo;

        System.out.print("New priority 1-4 (Enter to keep " + p.priority + "): ");
        String prStr = sc.nextLine().trim();
        int priority = prStr.isEmpty() ? p.priority : Integer.parseInt(prStr);

        passengerList.updateById(id, name, passport, priority);
        p.name = name; p.passportNo = passport; p.priority = priority;
        System.out.println("Passenger updated: " + id);
    }

    Passenger searchPassenger(int id) { return passengerAVL.search(id); }

    // ---------------- TICKET (core) ----------------

    int bookTicket(int flightNo, int passengerId, String date) {
        Flight f = flightBST.search(flightNo);
        if (f == null) { System.out.println("Flight not found."); return -1; }
        Passenger p = passengerAVL.search(passengerId);
        if (p == null) { System.out.println("Passenger not found."); return -1; }
        int idx = getFlightIndex(flightNo);
        if (idx < 0) { System.out.println("Flight index missing."); return -1; }

        SeatCircularQueue sq = seatQueues[idx];
        if (!sq.isEmpty()) {
            int seat = sq.allocate();
            seatHistory[idx].enqueue(seat);
            Ticket t = new Ticket(nextTicketId++, flightNo, passengerId, date, seat);
            ticketList.addBack(t);
            ticketBST.insert(t);
            boardingHeap.insert(p);
            System.out.println("Ticket booked! ID = " + t.ticketId + ", Seat = " + seat);
            return t.ticketId;
        } else {
            if (p.priority <= 2) {
                vipWaitlists[idx].insert(p);
                System.out.println("Flight full. Added to VIP waitlist: " + p.passengerId);
            } else if (p.priority == 3) {
                waitlists[idx].enqueue(p);
                System.out.println("Flight full. Added to standard waitlist: " + p.passengerId);
            } else {
                overflowWaitlists[idx].insert(p);
                System.out.println("Flight full. Added to overflow waitlist: " + p.passengerId);
            }
            return -1;
        }
    }

    void cancelTicket(int ticketId) {
        Ticket t = ticketBST.search(ticketId);
        if (t == null) { System.out.println("Ticket not found."); return; }

        ticketList.deleteById(ticketId);
        ticketBST.delete(ticketId);

        int idx = getFlightIndex(t.flightNo);
        if (idx >= 0) {
            seatQueues[idx].free(t.seatNo);

            Passenger promoted = null;
            if (!vipWaitlists[idx].isEmpty()) promoted = vipWaitlists[idx].extractMin();
            else if (!waitlists[idx].isEmpty()) promoted = waitlists[idx].dequeue();
            else if (!overflowWaitlists[idx].isEmpty()) promoted = overflowWaitlists[idx].extractMin();

            if (promoted != null) {
                int seat = seatQueues[idx].allocate();
                seatHistory[idx].enqueue(seat);
                Ticket nt = new Ticket(nextTicketId++, t.flightNo, promoted.passengerId,
                                       currentDate(), seat);
                ticketList.addBack(nt);
                ticketBST.insert(nt);
                boardingHeap.insert(promoted);
                System.out.println("Promoted from waitlist: " + promoted.passengerId +
                                   " -> Ticket " + nt.ticketId + ", Seat " + seat);
            }
        }
        System.out.println("Ticket cancelled: " + ticketId);
    }

    void updateTicket(int ticketId) {
        Ticket t = ticketBST.search(ticketId);
        if (t == null) { System.out.println("Ticket not found."); return; }

        System.out.print("New flight no (Enter to keep " + t.flightNo + "): ");
        String fStr = sc.nextLine().trim();
        int flightNo = fStr.isEmpty() ? t.flightNo : Integer.parseInt(fStr);

        System.out.print("New date (Enter to keep '" + t.bookingDate + "'): ");
        String date = sc.nextLine().trim();
        if (date.isEmpty()) date = t.bookingDate;

        System.out.print("New seat no (Enter to keep " + t.seatNo + "): ");
        String sStr = sc.nextLine().trim();
        int seatNo = sStr.isEmpty() ? t.seatNo : Integer.parseInt(sStr);

        ticketList.updateById(ticketId, flightNo, t.passengerId, date, seatNo);
        t.flightNo = flightNo;
        t.bookingDate = date;
        t.seatNo = seatNo;
        System.out.println("Ticket updated: " + ticketId);
    }

    Ticket searchTicket(int ticketId) { return ticketBST.search(ticketId); }

    // ---------------- REPORTS / SORTING ----------------

    void reportFlightsByTime() {
        Flight[] arr = flightList.toArray();
        if (arr.length == 0) { System.out.println("No flights."); return; }
        SortUtil.mergeSortFlightsByTime(arr, 0, arr.length - 1);
        System.out.println("\n--- Available Flights by Departure Time (Merge Sort) ---");
        for (Flight f : arr) f.displayRecord();
    }

    void reportFlightsByPrice() {
        Flight[] arr = flightList.toArray();
        if (arr.length == 0) { System.out.println("No flights."); return; }
        SortUtil.quickSortFlightsByPrice(arr, 0, arr.length - 1);
        System.out.println("\n--- Available Flights by Price (Quick Sort) ---");
        for (Flight f : arr) f.displayRecord();
    }

    void reportPassengersByName() {
        Passenger[] arr = passengerList.toArray();
        if (arr.length == 0) { System.out.println("No passengers."); return; }
        SortUtil.mergeSortPassengersByName(arr, 0, arr.length - 1);
        System.out.println("\n--- Passengers sorted by Name (Merge Sort) ---");
        for (Passenger p : arr) p.displayRecord();
    }

    void reportPassengersById() {
        Passenger[] arr = passengerList.toArray();
        if (arr.length == 0) { System.out.println("No passengers."); return; }
        SortUtil.quickSortPassengersById(arr, 0, arr.length - 1);
        System.out.println("\n--- Passengers sorted by ID (Quick Sort) ---");
        for (Passenger p : arr) p.displayRecord();
    }

    void reportTicketsByDate() {
        Ticket[] arr = ticketList.toArray();
        if (arr.length == 0) { System.out.println("No tickets."); return; }
        SortUtil.insertionSortTicketsByDate(arr);
        System.out.println("\n--- Tickets sorted by Booking Date (Insertion Sort) ---");
        for (Ticket t : arr) t.displayRecord();
    }

    // ---------------- BOARDING ----------------

    void startBoarding() {
        System.out.println("\n--- Boarding Order (Min Heap by priority) ---");
        if (boardingHeap.isEmpty()) { System.out.println("No passengers to board."); return; }
        int n = boardingHeap.getSize();
        for (int i = 0; i < n; i++) {
            Passenger p = boardingHeap.deleteMin();
            if (p != null) { System.out.print("Board now: "); p.displayRecord(); }
        }
    }

    // ---------------- DISPLAY ----------------

    void displayFlights() {
        System.out.println("\n=== Available Flights (read-only) ===");
        flightList.displayList();
    }

    void displayPassengers() {
        System.out.println("\n=== Registered Passengers ===");
        passengerList.displayList();
    }

    void displayTickets() {
        System.out.println("\n=== All Tickets ===");
        ticketList.displayList();
    }

    void displaySeats(int flightNo) {
        int idx = getFlightIndex(flightNo);
        if (idx < 0) { System.out.println("Flight not found."); return; }
        System.out.println("\n=== Seats for Flight " + flightNo + " ===");
        seatQueues[idx].displaySeats();
        seatHistory[idx].displayHistory();
        System.out.print("VIP waitlist: "); vipWaitlists[idx].displayQueue();
        System.out.print("Standard waitlist: "); waitlists[idx].displayQueue();
        System.out.print("Overflow waitlist: "); overflowWaitlists[idx].displayQueue();
    }

    String currentDate() { return LocalDate.now().toString(); }

    // ---------------- INPUT HELPERS ----------------

    int readInt(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try { return Integer.parseInt(s); }
            catch (NumberFormatException e) { System.out.println("Invalid number. Try again."); }
        }
    }

    double readDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = sc.nextLine().trim();
            try { return Double.parseDouble(s); }
            catch (NumberFormatException e) { System.out.println("Invalid number. Try again."); }
        }
    }

    String readLine(String prompt) {
        System.out.print(prompt);
        return sc.nextLine().trim();
    }

    // ---------------- MENU (Ticket-Only) ----------------

    void showMainMenu() {
        System.out.println("\n==============================================");
        System.out.println("   AIRPORT TICKET MANAGEMENT SYSTEM");
        System.out.println("==============================================");
        System.out.println("--- PASSENGER MANAGEMENT ---");
        System.out.println("1.  Register Passenger");
        System.out.println("2.  Update Passenger");
        System.out.println("3.  Delete Passenger");
        System.out.println("4.  Search Passenger by ID");
        System.out.println("5.  Search Passenger by Name");
        System.out.println("6.  Display All Passengers");
        System.out.println("7.  Show Last N Registered Passengers");
        System.out.println("--- FLIGHT VIEWING (read-only) ---");
        System.out.println("8.  View All Available Flights");
        System.out.println("9.  Search Flight by Number");
        System.out.println("10. Search Flights by Destination");
        System.out.println("11. Sort Flights by Departure Time");
        System.out.println("12. Sort Flights by Price");
        System.out.println("--- TICKET MANAGEMENT (CORE) ---");
        System.out.println("13. Book Ticket");
        System.out.println("14. Cancel Ticket");
        System.out.println("15. Update Ticket");
        System.out.println("16. Search Ticket by ID");
        System.out.println("17. Display All Tickets");
        System.out.println("18. Show Seat Availability & Waitlists for Flight");
        System.out.println("19. Sort Tickets by Booking Date");
        System.out.println("--- BOARDING ---");
        System.out.println("20. Start Boarding (Priority Min Heap)");
        System.out.println("--- REPORTS ---");
        System.out.println("21. Sort Passengers by Name");
        System.out.println("22. Sort Passengers by ID");
        System.out.println("0.  Exit");
        System.out.println("==============================================");
    }

    void run() {
        preloadFlights();
        boolean running = true;
        while (running) {
            showMainMenu();
            int choice = readInt("Enter choice: ");
            switch (choice) {
                case 1: {
                    String name = readLine("Passenger Name: ");
                    String passport = readLine("Passport No: ");
                    int pr = readInt("Priority (1=Emergency, 2=First, 3=Business, 4=Economy): ");
                    addPassenger(name, passport, pr);
                    break;
                }
                case 2: {
                    int id = readInt("Passenger ID to update: ");
                    updatePassenger(id);
                    break;
                }
                case 3: {
                    int id = readInt("Passenger ID to delete: ");
                    deletePassenger(id);
                    break;
                }
                case 4: {
                    int id = readInt("Passenger ID to search: ");
                    Passenger p = searchPassenger(id);
                    if (p == null) System.out.println("Passenger not found.");
                    else p.displayRecord();
                    break;
                }
                case 5: {
                    String name = readLine("Passenger Name to search: ");
                    passengerList.searchByName(name);
                    break;
                }
                case 6: displayPassengers(); break;
                case 7: {
                    int n = readInt("How many recent passengers? ");
                    passengerList.displayLastN(n);
                    break;
                }
                case 8: displayFlights(); break;
                case 9: {
                    int no = readInt("Flight No to search: ");
                    Flight f = flightBST.search(no);
                    if (f == null) System.out.println("Flight not found.");
                    else f.displayRecord();
                    break;
                }
                case 10: {
                    String dest = readLine("Destination to search: ");
                    flightList.searchByDestination(dest);
                    break;
                }
                case 11: reportFlightsByTime(); break;
                case 12: reportFlightsByPrice(); break;
                case 13: {
                    int fno = readInt("Flight No: ");
                    int pid = readInt("Passenger ID: ");
                    String date = readLine("Booking Date (YYYY-MM-DD): ");
                    bookTicket(fno, pid, date);
                    break;
                }
                case 14: {
                    int tid = readInt("Ticket ID to cancel: ");
                    cancelTicket(tid);
                    break;
                }
                case 15: {
                    int tid = readInt("Ticket ID to update: ");
                    updateTicket(tid);
                    break;
                }
                case 16: {
                    int tid = readInt("Ticket ID to search: ");
                    Ticket t = searchTicket(tid);
                    if (t == null) System.out.println("Ticket not found.");
                    else t.displayRecord();
                    break;
                }
                case 17: displayTickets(); break;
                case 18: {
                    int fno = readInt("Flight No: ");
                    displaySeats(fno);
                    break;
                }
                case 19: reportTicketsByDate(); break;
                case 20: startBoarding(); break;
                case 21: reportPassengersByName(); break;
                case 22: reportPassengersById(); break;
                case 0:
                    running = false;
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    // ========================================================
    // ======================== MAIN ==========================
    // ========================================================

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        AirportTicketManagementSystem sys = new AirportTicketManagementSystem(50, sc);
        sys.run();
        sc.close();
    }
}