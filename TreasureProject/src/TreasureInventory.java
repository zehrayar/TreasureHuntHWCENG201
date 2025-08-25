public class TreasureInventory {
    public static final int DEFAULT_CAPACITY = 16;
    public static final double LOAD_FACTOR_THRESHOLD = 0.75;

    public Node[] buckets;
    public int size;
    public int capacity;


    public static class Node {
        int key;
        Treasure value;
        Node next;

        Node(int key, Treasure value) {
            this.key = key;
            this.value = value;
            this.next = null;
        }
    }


    public TreasureInventory() {
        this.capacity = DEFAULT_CAPACITY;
        this.buckets = new Node[capacity];
        this.size = 0;
    }


    private int hash(int key) {
        return key % capacity;
    }


    public void addTreasure(Treasure treasure) {
        int index = hash(treasure.id);
        Node head = buckets[index];


        for (Node current = head; current != null; current = current.next) {
            if (current.key == treasure.id) {
                current.value = treasure;
                return;
            }
        }


        Node newNode = new Node(treasure.id, treasure);
        newNode.next = head;
        buckets[index] = newNode;
        size++;


        if ((1.0 * size) / capacity >= LOAD_FACTOR_THRESHOLD) {
            rehash();
        }
    }


    public void removeTreasure(int id) {
        int index = hash(id);
        Node head = buckets[index];
        Node prev = null;

        while (head != null) {
            if (head.key == id) {
                if (prev != null) {
                    prev.next = head.next;
                } else {
                    buckets[index] = head.next;
                }
                size--;
                return;
            }
            prev = head;
            head = head.next;
        }
    }


    public Treasure findTreasure(int id) {
        int index = hash(id);
        Node head = buckets[index];

        while (head != null) {
            if (head.key == id) {
                return head.value;
            }
            head = head.next;
        }
        return null;
    }


    public void printInventory() {
        for (int i = 0; i < capacity; i++) {
            Node head = buckets[i];
            while (head != null) {
                System.out.println(head.value);
                head = head.next;
            }
        }
    }


    private void rehash() {
        int oldCapacity = capacity;
        capacity *= 2;
        Node[] oldBuckets = buckets;
        buckets = new Node[capacity];
        size = 0;

        for (int i = 0; i < oldCapacity; i++) {
            Node head = oldBuckets[i];
            while (head != null) {
                addTreasure(head.value);
                head = head.next;
            }
        }
    }

}