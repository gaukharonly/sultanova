public class MyMinHeap {
    private final MyArrayList list = new MyArrayList();

    public void insert(Student item) {
        list.addLast(item);
        siftUp(list.size() - 1);
    }

    public Student extractMin() {
        Student min = list.getFirst();
        Student last = list.removeLast();
        if (!isEmpty()) {
            list.set(last, 0);
            siftDown(0);
        }
        return min;
    }

    public Student peek() {
        return list.getFirst();
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public int size() {
        return list.size();
    }

    private void siftUp(int i) {
        while (i > 0) {
            int parent = (i - 1) / 2;
            if (list.get(i).compareTo(list.get(parent)) >= 0) break;
            swap(i, parent);
            i = parent;
        }
    }

    private void siftDown(int i) {
        while (2 * i + 1 < list.size()) {
            int child = 2 * i + 1;
            int right = child + 1;
            if (right < list.size() && list.get(right).compareTo(list.get(child)) < 0) {
                child = right;
            }
            if (list.get(i).compareTo(list.get(child)) <= 0) break;
            swap(i, child);
            i = child;
        }
    }

    private void swap(int a, int b) {
        Student temp = list.get(a);
        list.set(list.get(b), a);
        list.set(temp, b);
    }
}