// Nama  : [Isi Nama Anda]
// NPM   : [Isi NPM Anda]
package tugas;

public class MainTugas {
    public static void main(String[] args) {

        // Array mata kuliah (ukuran tetap)
        String[] mataKuliah = {"Pemrograman Berbasis Objek 1", "Algoritma & Struktur Data", "Basis Data"};
        System.out.println("== Mata Kuliah ==");
        for (int i = 0; i < mataKuliah.length; i++) {
            System.out.println((i + 1) + ". " + mataKuliah[i]);
        }
        System.out.println();

        // Buat objek KelasKuliah dan tambah minimal 5 mahasiswa
        KelasKuliah kelas = new KelasKuliah();
        kelas.tambahMahasiswa(new Mahasiswa("Andi Pratama",   "2301001", 85.0));
        kelas.tambahMahasiswa(new Mahasiswa("Budi Santoso",   "2301002", 55.0));
        kelas.tambahMahasiswa(new Mahasiswa("Citra Dewi",     "2301003", 72.5));
        kelas.tambahMahasiswa(new Mahasiswa("Doni Firmansyah","2301004", 90.0));
        kelas.tambahMahasiswa(new Mahasiswa("Eka Rahayu",     "2301005", 45.0));

        kelas.tampilkanSemua();
        System.out.println();

        System.out.printf("Rata-rata nilai : %.2f%n", kelas.hitungRataRata());
        System.out.println("Jumlah lulus    : " + kelas.jumlahLulus());
        System.out.println();

        // Tambah mahasiswa baru, tampilkan jumlah terbaru
        System.out.println("Menambahkan mahasiswa baru...");
        kelas.tambahMahasiswa(new Mahasiswa("Fajar Nugroho", "2301006", 78.0));
        kelas.tampilkanSemua();
    }
}
