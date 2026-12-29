public class Main {
    public static void main(String[] args) {
        System.out.println("=== MyArrayList ===");
        testList(new MyArrayList());
        System.out.println("=== MyLinkedList ===");
        testList(new MyLinkedList());

        Student a = new Student("Ali", 80);
        Student b = new Student("Dana", 95);
        Student c = new Student("Arman", 70);

        System.out.println("=== MyStack ===");
        MyStack stack = new MyStack();
        stack.push(a);
        stack.push(b);
        stack.push(c);
        System.out.println("peek: " + stack.peek() + ", size: " + stack.size());
        while (!stack.isEmpty()) System.out.println(stack.pop());

        System.out.println("=== MyQueue ===");
        MyQueue queue = new MyQueue();
        queue.enqueue(a);
        queue.enqueue(b);
        queue.enqueue(c);
        System.out.println("peek: " + queue.peek() + ", size: " + queue.size());
        while (!queue.isEmpty()) System.out.println(queue.dequeue());

        System.out.println("=== MyMinHeap ===");
        MyMinHeap heap = new MyMinHeap();
        heap.insert(a);
        heap.insert(b);
        heap.insert(c);
        System.out.println("peek: " + heap.peek() + ", size: " + heap.size());
        while (!heap.isEmpty()) System.out.println(heap.extractMin());
    }

    private static void testList(MyList list) {
        Student a = new Student("Ali", 80);
        Student b = new Student("Dana", 95);
        Student c = new Student("Arman", 70);
        Student d = new Student("Aisha", 88);

        list.add(a);
        list.addLast(b);
        list.addFirst(c);
        list.add(d, 1);
        print("add", list);

        list.set(b, 1);
        print("set", list);

        System.out.println("get(2): " + list.get(2));
        System.out.println("first: " + list.getFirst() + ", last: " + list.getLast());
        System.out.println("indexOf: " + list.indexOf(b) + ", lastIndexOf: " + list.lastIndexOf(b));
        System.out.println("exists: " + list.exists(d));

        list.sort();
        print("sort", list);
        System.out.println("toArray length: " + list.toArray().length);

        System.out.println("remove(1): " + list.remove(1));
        System.out.println("removeFirst: " + list.removeFirst());
        System.out.println("removeLast: " + list.removeLast());
        print("after remove", list);

        for (int i = 0; i < 10; i++) list.add(new Student("S" + i, i));
        System.out.println("size: " + list.size());

        list.clear();
        System.out.println("size after clear: " + list.size());

        try {
            list.get(0);
        } catch (IndexOutOfBoundsException e) {
            System.out.println("error caught: " + e.getMessage());
        }
    }

    private static void print(String title, MyList list) {
        System.out.print(title + ": ");
        for (Student s : list) System.out.print(s + " ");
        System.out.println();
    }
}