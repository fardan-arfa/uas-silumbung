package uas.silumbung;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        DonasiLinkedList daftarDonasi = new DonasiLinkedList();
        RelawanCircularList relawan = new RelawanCircularList();
        AksiStack undoStack = new AksiStack(200);
        PenerimaQueue antreanPenerima = new PenerimaQueue(100);
        DonaturBST donaturBST = new DonaturBST();
        PetaGraf peta = buatPetaAwal();

        seedDataAwal(daftarDonasi, relawan, antreanPenerima, donaturBST);

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("\n=== SILUMBUNG (SDGs 2 & 12) ===");
            System.out.println("1. Lihat daftar donasi & ringkasan rekursif (P09, P10)");
            System.out.println("2. Tambah donasi (P10, P12)");
            System.out.println("3. Antrean penerima: lihat / daftar / distribusikan (P11, P12, P13)");
            System.out.println("4. Donatur BST: inorder / cari / min-max / hapus (P14)");
            System.out.println("5. Rute distribusi: BFS & Dijkstra (P15)");
            System.out.println("6. Undo aksi terakhir (P12)");
            System.out.println("0. Keluar");
            System.out.print("Pilih: ");

            String pilih = sc.nextLine().trim();
            switch (pilih) {
                case "1" -> {
                    daftarDonasi.tampil();
                    System.out.println("Total stok (rekursif): " + daftarDonasi.totalStokRekursif());
                    System.out.println("Item exp <= 5 hari (rekursif): " + daftarDonasi.hitungHampirKedaluwarsa(5));
                }
                case "2" -> {
                    System.out.print("ID: ");
                    String id = sc.nextLine().trim();
                    System.out.print("Nama: ");
                    String nama = sc.nextLine().trim();
                    System.out.print("Stok: ");
                    int stok = Integer.parseInt(sc.nextLine().trim());
                    System.out.print("Sisa hari kedaluwarsa: ");
                    int exp = Integer.parseInt(sc.nextLine().trim());
                    DonasiItem item = new DonasiItem(id, nama, stok, exp);
                    daftarDonasi.insertBelakang(item);
                    undoStack.push(new AksiStack.Aksi("TAMBAH_DONASI", item, null, stok));
                    System.out.println("Donasi ditambahkan.");
                }
                case "3" -> {
                    System.out.println("Relawan:");
                    relawan.tampil();
                    antreanPenerima.print();
                    System.out.print("Distribusikan 1 paket ke antrean terdepan? (y/n): ");
                    if (sc.nextLine().trim().equalsIgnoreCase("y")) {
                        if (antreanPenerima.isEmpty() || daftarDonasi.isEmpty()) {
                            System.out.println("Antrean atau stok kosong.");
                            break;
                        }
                        System.out.print("ID donasi yang dibagikan: ");
                        String id = sc.nextLine().trim();
                        DonasiItem item = daftarDonasi.cari(id);
                        if (item == null || item.stok <= 0) {
                            System.out.println("Donasi tidak ditemukan / stok habis.");
                            break;
                        }
                        String penerima = antreanPenerima.dequeue();
                        String petugas = relawan.putarKeBerikutnya();
                        item.stok -= 1;
                        undoStack.push(new AksiStack.Aksi("DISTRIBUSI", item, penerima, 1));
                        System.out.println("Terkirim ke " + penerima + " oleh " + petugas + " (" + item.nama + ")");
                    }
                }
                case "4" -> {
                    System.out.print("Inorder: ");
                    donaturBST.inorder();
                    System.out.println("Min: " + donaturBST.min() + " | Max: " + donaturBST.max());
                    System.out.print("Cari ID donatur (atau enter): ");
                    String s = sc.nextLine().trim();
                    if (!s.isEmpty()) {
                        int id = Integer.parseInt(s);
                        System.out.println("Hasil: " + donaturBST.search(id));
                    }
                }
                case "5" -> {
                    System.out.println("BFS dari Gudang: " + peta.bfs("Gudang"));
                    System.out.print("Asal: ");
                    String a = sc.nextLine().trim();
                    System.out.print("Tujuan: ");
                    String t = sc.nextLine().trim();
                    peta.ruteTerpendek(a, t);
                }
                case "6" -> {
                    if (undoStack.isEmpty()) {
                        System.out.println("Tidak ada aksi untuk di-undo.");
                        break;
                    }
                    AksiStack.Aksi aksi = undoStack.pop();
                    if ("TAMBAH_DONASI".equals(aksi.tipe)) {
                        daftarDonasi.hapus(aksi.item.id);
                        System.out.println("Undo tambah donasi: " + aksi.item.id);
                    } else if ("DISTRIBUSI".equals(aksi.tipe)) {
                        aksi.item.stok += aksi.jumlah;
                        if (aksi.penerima != null && !antreanPenerima.isFull()) {
                            antreanPenerima.enqueue(aksi.penerima);
                        }
                        System.out.println("Undo distribusi untuk: " + aksi.penerima);
                    }
                }
                case "0" -> {
                    System.out.println("Selesai.");
                    return;
                }
                default ->
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    private static PetaGraf buatPetaAwal() {
        String[] titik = {
            "Gudang", "Masjid", "DapurUmum", "PosRT1",
            "PosRT2", "BalaiDesa", "PosRT3", "PosRT4"
        };
        PetaGraf g = new PetaGraf(titik);
        g.tambahJalan("Gudang", "Masjid", 3);
        g.tambahJalan("Gudang", "DapurUmum", 5);
        g.tambahJalan("Masjid", "PosRT1", 2);
        g.tambahJalan("Masjid", "BalaiDesa", 6);
        g.tambahJalan("DapurUmum", "PosRT2", 4);
        g.tambahJalan("DapurUmum", "PosRT3", 7);
        g.tambahJalan("PosRT1", "PosRT2", 3);
        g.tambahJalan("PosRT2", "BalaiDesa", 2);
        g.tambahJalan("PosRT3", "PosRT4", 3);
        g.tambahJalan("BalaiDesa", "PosRT4", 5);
        g.tambahJalan("PosRT1", "PosRT4", 9);
        g.tambahJalan("Gudang", "PosRT3", 8);
        return g;
    }

    private static void seedDataAwal(
            DonasiLinkedList donasi,
            RelawanCircularList relawan,
            PenerimaQueue antrean,
            DonaturBST bst
    ) {
        String[] namaBarang = {
            "Beras 5kg", "Minyak Goreng", "Telur", "Mie Instan", "Sarden",
            "Gula Pasir", "Teh Celup", "Susu UHT", "Roti Tawar", "Air Mineral",
            "Tepung Terigu", "Kacang Hijau", "Biskuit", "Kecap Manis", "Garam",
            "Sabun Cuci", "Masker", "Bubur Bayi", "Kurma", "Sereal"
        };
        for (int i = 0; i < namaBarang.length; i++) {
            donasi.insertBelakang(new DonasiItem(
                    String.format("D%02d", i + 1),
                    namaBarang[i],
                    10 + (i % 7),
                    2 + (i % 14)
            ));
        }

        relawan.insert("Rina");
        relawan.insert("Budi");
        relawan.insert("Sari");
        relawan.insert("Dodi");

        for (int i = 1; i <= 20; i++) {
            antrean.enqueue("Warga-" + i);
            bst.insert(new DonaturBST.Donatur(100 + i * 7, "Donatur-" + i, i * 50));
        }
    }
}
