package bagian1.array;

// Latihan 1.4 No. 3 - Hitung bilangan genap
public class Latihan1_4c {
    public static void main(String[] args) {
        int[] angka = {4, 8, 15, 16, 23, 42};
        int genap = 0;
        for (int a : angka) {
            if (a % 2 == 0) genap++;
        }
        System.out.println("Jumlah genap: " + genap);
    }
}
