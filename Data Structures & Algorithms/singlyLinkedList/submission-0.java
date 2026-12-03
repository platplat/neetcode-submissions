class Node<T> {
    T el;
    Node<T> next;

    public Node(T el) {
        this.el = el;
        this.next = null;
    }

    public Node(T el, Node<T> next) {
        this.el = el;
        this.next = next;
    }
}

class LinkedList {
    Node<Integer> head;
    int size;

    public LinkedList() {
        head = null;
        size = 0;
    }

    public int get(int index) {
        if (head == null || index > size - 1) {
            return -1;
        }

        Node<Integer> current = head;
        for (int i = 0; i < index; i++) {
            current = current.next;
        }

        return current.el;
    }

    public void insertHead(int val) {
        head = new Node<>(val, head);
        size++;
    }

    public void insertTail(int val) {
        if (head == null) {
            head = new Node<>(val);
            size++;
            return;
        }

        Node<Integer> current = head;
        while (current.next != null) {
            current = current.next;
        }
        current.next = new Node<>(val);
        size++;
    }

    public boolean remove(int index) {
        if (head == null || index > size - 1) {
            return false;
        }

        if (index == 0) {
            head = head.next;
            size--;
            return true;
        }

        Node<Integer> current = head;
        for (int i = 0; i < index - 1; i++) {
            current = current.next;
        }
        
        current.next = current.next.next;
        size--;
        return true;
    }

    public ArrayList<Integer> getValues() {
        ArrayList<Integer> values = new ArrayList<>();

        Node<Integer> current = head;
        while (current != null) {
            values.add(current.el);
            current = current.next;
        }

        return values;
    }
}
