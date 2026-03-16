import java.util.Random;

public class modivtampilkan_simulasi {
    public static void main(String[] args) throws InterruptedException {

        int n = 10; // jumlah elemen
        int[] arr = new int[n];
        Random rand = new Random();

        System.out.println("Membuat array dengan " + n + " angka random (0-99)...");
        for (int i = 0; i < n; i++) {
            arr[i] = rand.nextInt(100);
        }

        System.out.print("Array Awal: [");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < n - 1)
                System.out.print(", ");
        }

        for (int pass = 1; pass < n; pass++) {
            int minIdx = n - pass;
            System.out.println();
            System.out.println("iterasi KE-" + pass);
            System.out.println(
                    " Mencari nilai TERKECIL di rentang [0] sampai [" + (n - pass) + "]");

            for (int j = n - pass - 1; j >= 0; j--) {
                System.out.print("  Membandingkan " + arr[minIdx]);
                System.out.println(" dengan " + arr[j]);

                if (arr[j] < arr[minIdx]) {
                    System.out.println("  Nilai " + arr[j] +
                            " LEBIH KECIL. Nilai terkecil saat ini adalah " + arr[j]);
                    minIdx = j;
                } else {
                }
                Thread.sleep(200);
            }

            if (minIdx != n - pass) {
                System.out.println(
                        "  SWAP: Menukar elemen TERKECIL [" + minIdx + "] (" + arr[minIdx] +
                                ") dengan [" + (n - pass) + "] (" + arr[n - pass] + ")");
                int temp = arr[minIdx];
                arr[minIdx] = arr[n - pass];
                arr[n - pass] = temp;
            } else {
                System.out.println(
                        "Elemen di posisi i["
                                + minIdx + "]sudah terkecil di rentang ini. Tidak ada pertukaran.");
            }
            System.out.print("  Array saat ini: [");
            for (int i = 0; i < n; i++) {
                System.out.print(arr[i]);
                if (i < n - 1)
                    System.out.print(", ");
            }
            System.out.println("]");
            System.out.println("--- Akhir Pass " + pass + " ---\n");
            Thread.sleep(500);
        }
        System.out.println("=============================================");
        System.out.println("Array Setelah Diurutkan (Descending):");
        System.out.print("[");
        for (int i = 0; i < n; i++) {
            System.out.print(arr[i]);
            if (i < n - 1)
                System.out.print(", ");
        }
    }
}