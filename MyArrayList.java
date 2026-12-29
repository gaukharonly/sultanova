import java.util.Iterator;

public class MyArrayList implements MyList {
    private Student[] data = new Student[5];
    private int length = 0;

    public void add(Student item) {
        add(item, length);
    }

    public void set(Student item, int index) {
        checkIndex(index);
        data[index] = item;
    }

    public void add(Student item, int index) {
        if (index < 0 || index > length) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
        if (length == data.length) grow();
        for (int i = length; i > index; i--) {
            data[i] = data[i - 1];
        }
        data[index] = item;
        length++;
    }

    public void addFirst(Student item) {
        add(item, 0);
    }

    public void addLast(Student item) {
        add(item, length);
    }

    public Student get(int index) {
        checkIndex(index);
        return data[index];
    }

    public Student getFirst() {
        return get(0);
    }

    public Student getLast() {
        return get(length - 1);
    }

    public Student remove(int index) {
        checkIndex(index);
        Student removed = data[index];
        for (int i = index; i < length - 1; i++) {
            data[i] = data[i + 1];
        }
        data[--length] = null;
        return removed;
    }

    public Student removeFirst() {
        return remove(0);
    }

    public Student removeLast() {
        return remove(length - 1);
    }

    // bubble sort
    public void sort() {
        for (int i = 0; i < length - 1; i++) {
            for (int j = 0; j < length - 1 - i; j++) {
                if (data[j].compareTo(data[j + 1]) > 0) {
                    Student temp = data[j];
                    data[j] = data[j + 1];
                    data[j + 1] = temp;
                }
            }
        }
    }

    public int indexOf(Student item) {
        for (int i = 0; i < length; i++) {
            if (data[i].equals(item)) return i;
        }
        return -1;
    }

    public int lastIndexOf(Student item) {
        for (int i = length - 1; i >= 0; i--) {
            if (data[i].equals(item)) return i;
        }
        return -1;
    }

    public boolean exists(Student item) {
        return indexOf(item) != -1;
    }

    public Student[] toArray() {
        Student[] result = new Student[length];
        for (int i = 0; i < length; i++) {
            result[i] = data[i];
        }
        return result;
    }

    public void clear() {
        data = new Student[5];
        length = 0;
    }

    public int size() {
        return length;
    }

    public Iterator<Student> iterator() {
        return new Iterator<Student>() {
            private int current = 0;

            public boolean hasNext() {
                return current < length;
            }

            public Student next() {
                return get(current++);
            }
        };
    }

    private void grow() {
        Student[] bigger = new Student[data.length * 2];
        for (int i = 0; i < length; i++) {
            bigger[i] = data[i];
        }
        data = bigger;
    }

    private void checkIndex(int index) {
        if (index < 0 || index >= length) {
            throw new IndexOutOfBoundsException("Index: " + index);
        }
    }
}