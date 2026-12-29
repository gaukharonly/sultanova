import java.util.Iterator;

public class MyLinkedList implements MyList {
    private class MyNode {
        Student element;
        MyNode next;
        MyNode prev;

        MyNode(Student element) {
            this.element = element;
        }
    }

    private MyNode head;
    private MyNode tail;
    private int size = 0;

    public void add(Student item) {
        addLast(item);
    }

    public void set(Student item, int index) {
        getNode(index).element = item;
    }

    public void add(Student item, int index) {
        if (index < 0 || index > size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        if (index == 0) {
            addFirst(item);
        } else if (index == size) {
            addLast(item);
        } else {
            MyNode after = getNode(index);
            MyNode node = new MyNode(item);
            node.prev = after.prev;
            node.next = after;
            after.prev.next = node;
            after.prev = node;
            size++;
        }
    }

    public void addFirst(Student item) {
        MyNode node = new MyNode(item);
        if (head == null) {
            head = tail = node;
        } else {
            node.next = head;
            head.prev = node;
            head = node;
        }
        size++;
    }

    public void addLast(Student item) {
        MyNode node = new MyNode(item);
        if (tail == null) {
            head = tail = node;
        } else {
            node.prev = tail;
            tail.next = node;
            tail = node;
        }
        size++;
    }

    public Student get(int index) {
        return getNode(index).element;
    }

    public Student getFirst() {
        return get(0);
    }

    public Student getLast() {
        return get(size - 1);
    }

    public Student remove(int index) {
        MyNode node = getNode(index);
        if (node.prev == null) head = node.next;
        else node.prev.next = node.next;

        if (node.next == null) tail = node.prev;
        else node.next.prev = node.prev;

        size--;
        return node.element;
    }

    public Student removeFirst() {
        return remove(0);
    }

    public Student removeLast() {
        return remove(size - 1);
    }

    // bubble sort: swap elements inside nodes
    public void sort() {
        for (int i = 0; i < size - 1; i++) {
            MyNode node = head;
            for (int j = 0; j < size - 1 - i; j++) {
                if (node.element.compareTo(node.next.element) > 0) {
                    Student temp = node.element;
                    node.element = node.next.element;
                    node.next.element = temp;
                }
                node = node.next;
            }
        }
    }

    public int indexOf(Student item) {
        int i = 0;
        for (MyNode n = head; n != null; n = n.next, i++) {
            if (n.element.equals(item)) return i;
        }
        return -1;
    }

    public int lastIndexOf(Student item) {
        int i = size - 1;
        for (MyNode n = tail; n != null; n = n.prev, i--) {
            if (n.element.equals(item)) return i;
        }
        return -1;
    }

    public boolean exists(Student item) {
        return indexOf(item) != -1;
    }

    public Student[] toArray() {
        Student[] result = new Student[size];
        int i = 0;
        for (MyNode n = head; n != null; n = n.next) {
            result[i++] = n.element;
        }
        return result;
    }

    public void clear() {
        head = tail = null;
        size = 0;
    }

    public int size() {
        return size;
    }

    public Iterator<Student> iterator() {
        return new Iterator<Student>() {
            private MyNode current = head;

            public boolean hasNext() {
                return current != null;
            }

            public Student next() {
                Student element = current.element;
                current = current.next;
                return element;
            }
        };
    }

    private MyNode getNode(int index) {
        if (index < 0 || index >= size) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        MyNode node = head;
        for (int i = 0; i < index; i++) {
            node = node.next;
        }
        return node;
    }
}