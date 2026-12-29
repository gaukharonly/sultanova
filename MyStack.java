public class MyStack {
    private final MyArrayList list = new MyArrayList();

    public void push(Student item) {
        list.addLast(item);
    }

    public Student pop() {
        return list.removeLast();
    }

    public Student peek() {
        return list.getLast();
    }

    public boolean isEmpty() {
        return list.size() == 0;
    }

    public int size() {
        return list.size();
    }
}