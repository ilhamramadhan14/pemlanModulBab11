import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Pemain {
    String nama;
    int tinggi;
    int berat;

    public Pemain(String nama, int tinggi, int berat) {
        this.nama = nama;
        this.tinggi = tinggi;
        this.berat = berat;
    }

    @Override
    public String toString() {
        return nama + " (Tinggi: " + tinggi + " cm, Berat: " + berat + " kg)";
    }
}

class SortByTinggi implements Comparator<Pemain> {
    public int compare(Pemain a, Pemain b) {
        return a.tinggi - b.tinggi;
    }
}

class SortByBerat implements Comparator<Pemain> {
    public int compare(Pemain a, Pemain b) {
        return a.berat - b.berat;
    }
}

public class DataTimFutsal {
    public static void main(String[] args) {
        ArrayList<Pemain> timA = new ArrayList<>();
        timA.add(new Pemain("A1", 168, 50));
        timA.add(new Pemain("A2", 170, 60));
        timA.add(new Pemain("A3", 165, 56));
        timA.add(new Pemain("A4", 168, 55));
        timA.add(new Pemain("A5", 172, 60));
        timA.add(new Pemain("A6", 170, 70));
        timA.add(new Pemain("A7", 169, 66));
        timA.add(new Pemain("A8", 165, 56));
        timA.add(new Pemain("A9", 168, 72));
        timA.add(new Pemain("A10", 166, 56));

        ArrayList<Pemain> timB = new ArrayList<>();
        timB.add(new Pemain("B1", 170, 66));
        timB.add(new Pemain("B2", 167, 60));
        timB.add(new Pemain("B3", 165, 59));
        timB.add(new Pemain("B4", 166, 58));
        timB.add(new Pemain("B5", 168, 58));
        timB.add(new Pemain("B6", 175, 71));
        timB.add(new Pemain("B7", 172, 68));
        timB.add(new Pemain("B8", 171, 68));
        timB.add(new Pemain("B9", 171, 65));
        timB.add(new Pemain("B10", 169, 60));

        // 1a sorting tinggi
        Collections.sort(timA, new SortByTinggi());
        System.out.println("\n===========================================");
        System.out.println("Tim A - Tinggi Menaik:");
        System.out.println("===========================================");
        for (Pemain p : timA) System.out.println(p);
        
        Collections.sort(timA, Collections.reverseOrder(new SortByTinggi()));
        System.out.println("\n===========================================");
        System.out.println("Tim A - Tinggi Menurun:");
        System.out.println("===========================================");
        for (Pemain p : timA) System.out.println(p);

        Collections.sort(timB, new SortByTinggi());
        System.out.println("\n===========================================");
        System.out.println("Tim B - Tinggi Menaik:");
        System.out.println("===========================================");
        for (Pemain p : timB) System.out.println(p);
        
        Collections.sort(timB, Collections.reverseOrder(new SortByTinggi()));
        System.out.println("\n===========================================");
        System.out.println("Tim B - Tinggi Menurun:");
        System.out.println("===========================================");
        for (Pemain p : timB) System.out.println(p);

        // 1b sorting berat 
        Collections.sort(timA, new SortByBerat());
        System.out.println("\n===========================================");
        System.out.println("Tim A - Berat Menaik:");
        System.out.println("===========================================");
        for (Pemain p : timA) System.out.println(p);
        
        Collections.sort(timA, Collections.reverseOrder(new SortByBerat()));
        System.out.println("\n===========================================");
        System.out.println("Tim A - Berat Menurun:");
        System.out.println("===========================================");
        for (Pemain p : timA) System.out.println(p);

        Collections.sort(timB, new SortByBerat());
        System.out.println("\n===========================================");
        System.out.println("Tim B - Berat Menaik:");
        System.out.println("===========================================");
        for (Pemain p : timB) System.out.println(p);
        
        Collections.sort(timB, Collections.reverseOrder(new SortByBerat()));
        System.out.println("\n===========================================");
        System.out.println("Tim B - Berat Menurun");
        System.out.println("===========================================");
        for (Pemain p : timB) System.out.println(p);

        // 1c nilai maksimum minimum
        Pemain maxTinggiA = Collections.max(timA, new SortByTinggi());
        Pemain minTinggiA = Collections.min(timA, new SortByTinggi());
        System.out.println("\n===========================================");
        System.out.println("Max Tinggi Tim A: " + maxTinggiA);
        System.out.println("Min Tinggi Tim A: " + minTinggiA);
        System.out.println("===========================================");

        Pemain maxBeratB = Collections.max(timB, new SortByBerat());
        Pemain minBeratB = Collections.min(timB, new SortByBerat());
        System.out.println("\n===========================================");
        System.out.println("Max Berat Tim B: " + maxBeratB);
        System.out.println("Min Berat Tim B: " + minBeratB);
        System.out.println("===========================================");

        // 1d copy tim B ke tim C
        ArrayList<Pemain> timC = new ArrayList<>();
        Collections.copy(timC, timB);
        System.out.println("\n===========================================");
        System.out.println("Tim C (Hasil Copy dari Tim B):");
        for (Pemain p : timC) System.out.println(p);
        System.out.println("===========================================");

        ArrayList<Integer> tinggiTimA = new ArrayList<>();
        ArrayList<Integer> tinggiTimB = new ArrayList<>();
        ArrayList<Integer> beratTimA = new ArrayList<>();
        ArrayList<Integer> beratTimB = new ArrayList<>();

        for (Pemain p : timB){ 
            tinggiTimB.add(p.tinggi);
        }
        Collections.sort(tinggiTimB); 

        for (Pemain p : timA){
            beratTimA.add(p.berat);
        }
        Collections.sort(beratTimA); 

        // 2b cari tinggi 168 dan 160 di tim B 
        int cariTinggi1 = 168;
        int hasilTinggi1 = Collections.binarySearch(tinggiTimB, cariTinggi1);
        if (hasilTinggi1 >= 0) {
            System.out.println("Tinggi " + cariTinggi1 + " cm di Tim B -> Jumlah: " + Collections.frequency(tinggiTimB, cariTinggi1) + " pemain");
        } else {
            System.out.println("Tinggi " + cariTinggi1 + " cm di Tim B -> Jumlah: 0 pemain");
        }

        int cariTinggi2 = 160;
        int hasilTinggi2 = Collections.binarySearch(tinggiTimB, cariTinggi2);
        if (hasilTinggi2 >= 0) {
            System.out.println("Tinggi " + cariTinggi2 + " cm di Tim B -> Jumlah: " + Collections.frequency(tinggiTimB, cariTinggi2) + " pemain");
        } else {
            System.out.println("Tinggi " + cariTinggi2 + " cm di Tim B -> Jumlah: 0 pemain");
        }

        // 2c cari pemain berat 56 dan 53 di tim A
        int cariBerat1 = 56;
        int hasilBerat1 = Collections.binarySearch(beratTimA, cariBerat1);
        if (hasilBerat1 >= 0) {
            System.out.println("Berat " + cariBerat1 + " kg di Tim A -> Jumlah: " + Collections.frequency(beratTimA, cariBerat1) + " pemain");
        } else {
            System.out.println("Berat " + cariBerat1 + " kg di Tim A -> Jumlah: 0 pemain");
        }

        int cariBerat2 = 53;
        int hasilBerat2 = Collections.binarySearch(beratTimA, cariBerat2);
        if (hasilBerat2 >= 0) {
            System.out.println("Berat " + cariBerat2 + " kg di Tim A -> Jumlah: " + Collections.frequency(beratTimA, cariBerat2) + " pemain");
        } else {
            System.out.println("Berat " + cariBerat2 + " kg di Tim A -> Jumlah: 0 pemain");
        }

        // 2d apakah pemain di tim A ada yg punya tinggi/berat yang sama dengan tim B?
        boolean tinggiSama = Collections.disjoint(tinggiTimB, tinggiTimA);
        boolean beratSama = Collections.disjoint(beratTimA, beratTimB);
        if (tinggiSama){
            System.out.println("\nAda tinggi yang sama antara tim A dan tim B");
        } else{
            System.out.println("\nTidak ada tinggi yang sama antara tim A dan tim B");
        }

        if(beratSama){
            System.out.println("Ada berat yang sama antara tim A dan tim B");
        } else{
            System.out.println("Tidak ada berat yang sama antara tim A dan tim B");
        }
    }
}