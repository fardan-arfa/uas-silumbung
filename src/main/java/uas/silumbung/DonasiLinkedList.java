package uas.silumbung;

public class DonasiLinkedList {
    private static class Node {
        DonasiItem data;
        Node next;
        Node(DonasiItem data) { this.data = data; }
    }

    private Node head;
    private Node tail;
    private int size;

    public boolean isEmpty() { return head == null; }

    public void insertDepan(DonasiItem item) {
        Node baru = new Node(item);
        if (head == null) {
            head = tail = baru;
        } else {
            baru.next = head;
            head = baru;
        }
        size++;
    }

    public void insertBelakang(DonasiItem item) {
        Node baru = new Node(item);
        if (head == null) {
            head = tail = baru;
        } else {
            tail.next = baru;
            tail = baru;
        }
        size++;
    }

    public DonasiItem hapus(String id) {
        if (head == null) return null;
        if (head.data.id.equalsIgnoreCase(id)) {
            DonasiItem removed = head.data;
            head = head.next;
            if (head == null) tail = null;
            size--;
            return removed;
        }
        Node prev = head;
        Node curr = head.next;
        while (curr != null && !curr.data.id.equalsIgnoreCase(id)) {
            prev = curr;
            curr = curr.next;
        }
        if (curr == null) return null;
        DonasiItem removed = curr.data;
        prev.next = curr.next;
        if (curr == tail) tail = prev;
        size--;
        return removed;
    }

    public DonasiItem cari(String id) {
        Node curr = head;
        while (curr != null) {
            if (curr.data.id.equalsIgnoreCase(id)) return curr.data;
            curr = curr.next;
        }
        return null;
    }

    public void tampil() {
        if (head == null) {
            System.out.println("(Daftar donasi kosong)");
            return;
        }
        Node curr = head;
        int i = 1;
        while (curr != null) {
            System.out.println(i++ + ". " + curr.data);
            curr = curr.next;
        }
    }

    public int totalStokRekursif() {
        return totalStokRekursif(head);
    }

    // P09 - Rekursi #1: menjumlahkan stok seluruh node linked list
    private int totalStokRekursif(Node n) {
        if (n == null) return 0;
        return n.data.stok + totalStokRekursif(n.next);
    }

    public int hitungHampirKedaluwarsa(int batasHari) {
        return hitungHampirKedaluwarsa(head, batasHari);
    }

    // P09 - Rekursi #2: menghitung item donasi yang kedaluwarsa <= batasHari
    private int hitungHampirKedaluwarsa(Node n, int batasHari) {
        if (n == null) return 0;
        int cocok = (n.data.hariKedaluwarsa <= batasHari) ? 1 : 0;
        return cocok + hitungHampirKedaluwarsa(n.next, batasHari);
    }

    public int getSize() { return size; }
}