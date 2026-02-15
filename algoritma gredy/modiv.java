import java.util.Random;

public class program2 {
    public static void main(String[] args) throws InterruptedException {
        int[] pecahan = { 100000, 50000, 20000, 10000, 5000, 2000, 1000, 500, 100 };

        // Generate random amount between 100,000 and 3,000,000
        Random random = new Random();
        int jumlahAwal = random.nextInt(2900000) + 100000;
        int jumlah = jumlahAwal;

        System.out.println("=".repeat(60));
        System.out.println("SIMULASI ALGORITMA GREEDY - PENUKARAN UANG");
        System.out.println("=".repeat(60));
        System.out.println("Jumlah Awal: Rp " + jumlahAwal);
        System.out.println("=".repeat(60));
        Thread.sleep(1500);

        int iterasi = 0;

        for (int i = 0; i < pecahan.length; i++) {
            if (jumlah >= pecahan[i]) {
                iterasi++;

                System.out.println("\n--- ITERASI " + iterasi + " ---");
                Thread.sleep(800);

                System.out.println("Jumlah        : Rp " + jumlah);
                Thread.sleep(500);

                int lembar = jumlah / pecahan[i];
                System.out.println("Pecahan       : Rp " + pecahan[i]);
                Thread.sleep(500);

                System.out.println("Jumlah pecahan : " + lembar + " lembar");
                Thread.sleep(500);

                jumlah %= pecahan[i];
                System.out.println("Sisa          : Rp " + jumlah);
                Thread.sleep(800);
            }
        }

        System.out.println("\n" + "=".repeat(60));
        if (jumlah == 0) {
            System.out.println("SELESAI - Tidak ada sisa uang");
        } else {
            System.out.println("SELESAI - Sisa uang yang tidak dapat ditukar: Rp " + jumlah);
        }
        System.out.println("=".repeat(60));
    }
}
