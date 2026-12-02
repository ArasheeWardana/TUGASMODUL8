import java.util.ArrayList;
import java.util.List;

public class CustomStack<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data, Node<T> next) {
            this.data = data;
            this.next = next;
        }
    }

    private Node<T> top;
    private int count;

    public void push(T item) {
        top = new Node<>(item, top);
        count++;
    }

    public T pop() {
        if (isEmpty()) {
            throw new IllegalStateException("Riwayat (Stack) kosong!");
        }
        T data = top.data;
        top = top.next;
        count--;
        return data;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Riwayat (Stack) kosong!");
        }
        return top.data;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }

    public void clear() {
        top = null;
        count = 0;
    }

    public List<T> toList() {
        List<T> result = new ArrayList<>();
        Node<T> current = top;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }
}