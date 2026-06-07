package bagian2.arraylist;

import java.util.ArrayList;

// Latihan 2.5 No. 1 - Daftar belanja
public class Latihan2_5a {
    public static void main(String[] args) {
        ArrayList<String> daftarBelanja = new ArrayList<>();
        daftarBelanja.add("Beras");
        daftarBelanja.add("Minyak Goreng");
        daftarBelanja.add("Gula");
        daftarBelanja.add("Telur");

        System.out.println("Sebelum hapus: " + daftarBelanja);
        daftarBelanja.remove(1); // hapus item ke-2 (indeks 1)
        System.out.println("Setelah hapus: " + daftarBelanja);
        System.out.println("Jumlah akhir : " + daftarBelanja.size());
    }
}
