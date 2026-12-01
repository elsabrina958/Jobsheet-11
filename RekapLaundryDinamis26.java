import java.util.Scanner;

public class RekapLaundryDinamis26 {

    static void inputData(Scanner sc, String[] layanan, int[] harga, int[][] data) {
        for (int i = 0; i < data.length; i++) {
            sc.nextLine(); // buang sisa enter
            System.out.print("\nNama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga per kg " + layanan[i] + " (Rp): ");
            harga[i] = sc.nextInt();
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("  Berat Hari ke-" + (j + 1) + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilkanTabel(String[] layanan, int[] harga, int[][] data) {
        System.out.println("\n=== Rekap Berat Cucian (kg) ===");
        System.out.printf("%-15s %-10s", "Layanan", "Harga/kg");
        for (int j = 0; j < data[0].length; j++) {
            System.out.printf("%10s", "Hari ke-" + (j + 1));
        }
        System.out.println();
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s Rp%-8d", layanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf("%10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(String[] layanan, int[][] data) {
        int idxMax = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxMax)) {
                idxMax = i;
            }
        }
        System.out.println("\nLayanan dengan total berat tertinggi: " + layanan[idxMax]
                + " (" + totalPerLayanan(data, idxMax) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int maxTotal = -1;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > maxTotal) {
                maxTotal = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void hitungPendapatan(String[] layanan, int[] harga, int[][] data) {
        long totalSemua = 0;
        System.out.println("\n=== Pendapatan per Layanan ===");
        for (int i = 0; i < data.length; i++) {
            long pendapatan = (long) totalPerLayanan(data, i) * harga[i];
            totalSemua += pendapatan;
            System.out.println(layanan[i] + ": Rp" + String.format("%,d", pendapatan));
        }
        System.out.println("Total pendapatan: Rp" + String.format("%,d", totalSemua));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int jmlHari = sc.nextInt();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        int[][] data = new int[jmlLayanan][jmlHari];

        inputData(sc, layanan, harga, data);
        tampilkanTabel(layanan, harga, data);

        System.out.println("\n=== Total Berat per Layanan ===");
        for (int i = 0; i < jmlLayanan; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(layanan, data);
        System.out.println("Hari tersibuk: Hari ke-" + (hariTersibuk(data) + 1));

        hitungPendapatan(layanan, harga, data);
        sc.close();
    }
}