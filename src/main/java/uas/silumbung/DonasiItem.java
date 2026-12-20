package uas.silumbung;

public class DonasiItem {
    public final String id;
    public final String nama;
    public int stok;
    public final int hariKedaluwarsa;

    public DonasiItem(String id, String nama, int stok, int hariKedaluwarsa) {
        this.id = id;
        this.nama = nama;
        this.stok = stok;
        this.hariKedaluwarsa = hariKedaluwarsa;
    }

    @Override
    public String toString() {
        return String.format("[%s] %s | stok=%d | exp=%d hari", id, nama, stok, hariKedaluwarsa);
    }
}