package bagian2.arraylist;

import java.util.ArrayList;

// Latihan 2.5 No. 2 - Nilai terbesar
public class Latihan2_5b {
    public static void main(String[] args) {
        ArrayList<Integer> nilai = new ArrayList<>();
        nilai.add(70);
        nilai.add(95);
        nilai.add(60);
        nilai.add(88);
        nilai.add(75);

        int max = nilai.get(0);
        for (int n : nilai) {
            if (n > max) max = n;
        }
        System.out.println("Terbesar: " + max);
    }
}
