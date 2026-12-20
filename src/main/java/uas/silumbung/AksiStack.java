package uas.silumbung;

public class AksiStack {
    public static class Aksi {
        public final String tipe; // "TAMBAH_DONASI", "DISTRIBUSI", "DAFTAR_PENERIMA"
        public final DonasiItem item;
        public final String penerima;
        public final int jumlah;

        public Aksi(String tipe, DonasiItem item, String penerima, int jumlah) {
            this.tipe = tipe;
            this.item = item;
            this.penerima = penerima;
            this.jumlah = jumlah;
        }
    }

    private final Aksi[] data;
    private int top;

    public AksiStack(int kapasitas) {
        data = new Aksi[kapasitas];
        top = -1;
    }

    public boolean isEmpty() { return top == -1; }
    public boolean isFull() { return top == data.length - 1; }

    public void push(Aksi aksi) {
        if (isFull()) throw new IllegalStateException("Stack penuh (overflow)");
        data[++top] = aksi;
    }

    public Aksi pop() {
        if (isEmpty()) throw new IllegalStateException("Stack kosong (underflow)");
        Aksi res = data[top];
        data[top--] = null;
        return res;
    }

    public Aksi peek() {
        if (isEmpty()) throw new IllegalStateException("Stack kosong");
        return data[top];
    }

    public void clear() {
        for (int i = 0; i <= top; i++) data[i] = null;
        top = -1;
    }
}