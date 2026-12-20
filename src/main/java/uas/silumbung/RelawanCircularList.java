package uas.silumbung;

public class RelawanCircularList {
    private static class Node {
        String nama;
        Node next;
        Node(String nama) { this.nama = nama; }
    }

    private Node head;
    private Node tail;
    private int size;

    public boolean isEmpty() { return head == null; }

    public void insert(String nama) {
        Node baru = new Node(nama);
        if (head == null) {
            head = tail = baru;
            baru.next = baru;
        } else {
            tail.next = baru;
            tail = baru;
            tail.next = head;
        }
        size++;
    }

    public boolean hapus(String nama) {
        if (head == null) return false;
        Node curr = head;
        Node prev = tail;
        do {
            if (curr.nama.equalsIgnoreCase(nama)) {
                if (curr == head && curr == tail) {
                    head = tail = null;
                } else {
                    prev.next = curr.next;
                    if (curr == head) head = curr.next;
                    if (curr == tail) tail = prev;
                    tail.next = head;
                }
                size--;
                return true;
            }
            prev = curr;
            curr = curr.next;
        } while (curr != head);
        return false;
    }

    public String peekGiliran() {
        return head == null ? null : head.nama;
    }

    public String putarKeBerikutnya() {
        if (head == null) return null;
        String aktif = head.nama;
        tail = head;
        head = head.next;
        tail.next = head;
        return aktif;
    }

    public void tampil() {
        if (head == null) {
            System.out.println("(Tidak ada relawan)");
            return;
        }
        Node curr = head;
        int i = 1;
        do {
            String penanda = (curr == head) ? " [GILIRAN AKTIF]" : "";
            System.out.println(i++ + ". " + curr.nama + penanda);
            curr = curr.next;
        } while (curr != head);
    }

    public int getSize() { return size; }
}