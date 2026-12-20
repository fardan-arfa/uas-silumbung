package uas.silumbung;

public class PenerimaQueue {
    private final String[] data;
    private int front;
    private int rear;
    private int count;

    public PenerimaQueue(int kapasitas) {
        data = new String[kapasitas];
        front = 0;
        rear = -1;
        count = 0;
    }

    public boolean isEmpty() { return count == 0; }
    public boolean isFull() { return count == data.length; }

    public void enqueue(String nama) {
        if (isFull()) throw new IllegalStateException("Antrean penuh (overflow)");
        rear = (rear + 1) % data.length;
        data[rear] = nama;
        count++;
    }

    public String dequeue() {
        if (isEmpty()) throw new IllegalStateException("Antrean kosong (underflow)");
        String res = data[front];
        data[front] = null;
        front = (front + 1) % data.length;
        count--;
        return res;
    }

    public void clear() {
        for (int i = 0; i < data.length; i++) data[i] = null;
        front = 0;
        rear = -1;
        count = 0;
    }

    public void print() {
        if (isEmpty()) {
            System.out.println("(Antrean penerima kosong)");
            return;
        }
        System.out.print("[DEPAN] ");
        for (int i = 0; i < count; i++) {
            int idx = (front + i) % data.length;
            System.out.print(data[idx] + (i < count - 1 ? " -> " : ""));
        }
        System.out.println(" [BELAKANG]");
    }
}