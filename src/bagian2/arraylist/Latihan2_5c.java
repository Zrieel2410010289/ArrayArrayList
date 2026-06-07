package bagian2.arraylist;

import java.util.ArrayList;

// Latihan 2.5 No. 3 - Nama berawalan huruf A
public class Latihan2_5c {
    public static void main(String[] args) {
        ArrayList<String> nama = new ArrayList<>();
        String[] data = {"Andi", "Budi", "Ayu", "Citra", "Adit", "Doni"};
        for (String d : data) nama.add(d);

        System.out.println("Nama berawalan huruf A:");
        for (String n : nama) {
            if (n.startsWith("A")) System.out.println(n);
        }
    }
}
