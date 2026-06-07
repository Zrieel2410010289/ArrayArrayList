package bagian1.array;

// Latihan 1.4 No. 2 - Nama hari dengan lebih dari 5 huruf
public class Latihan1_4b {
    public static void main(String[] args) {
        String[] namaHari = {"Senin", "Selasa", "Rabu", "Kamis", "Jumat"};
        System.out.println("Nama hari dengan lebih dari 5 huruf:");
        for (String hari : namaHari) {
            if (hari.length() > 5) {
                System.out.println(hari);
            }
        }
    }
}
