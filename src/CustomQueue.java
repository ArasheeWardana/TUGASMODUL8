import java.util.ArrayList;
import java.util.List;

public class CustomQueue<T> {
    private static class Node<T> {
        T data;
        Node<T> next;
        Node(T data) {
            this.data = data;
        }
    }

    private Node<T> front;
    private Node<T> rear;
    private int count;

    public void enqueue(T item) {
        Node<T> newNode = new Node<>(item);
        if (rear == null) {
            front = rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }
        count++;
    }

    public T dequeue() {
        if (isEmpty()) {
            throw new IllegalStateException("Antrean (Queue) kosong!");
        }
        T data = front.data;
        front = front.next;
        if (front == null) {
            rear = null;
        }
        count--;
        return data;
    }

    public T peek() {
        if (isEmpty()) {
            throw new IllegalStateException("Antrean (Queue) kosong!");
        }
        return front.data;
    }

    public boolean isEmpty() {
        return count == 0;
    }

    public int size() {
        return count;
    }

    public List<T> toList() {
        List<T> result = new ArrayList<>();
        Node<T> current = front;
        while (current != null) {
            result.add(current.data);
            current = current.next;
        }
        return result;
    }
}