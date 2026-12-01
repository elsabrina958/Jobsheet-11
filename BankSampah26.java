import java.util.Scanner;

public class BankSampah26 {

    static double[] inputSetoran(Scanner sc, int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilkanSetoran(double[] setoran) {
        System.out.println("\n=== Data Setoran Nasabah ===");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah " + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double hitungTotal(double[] setoran) {
        double total = 0;
        for (double s : setoran) {
            total += s;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxMax = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxMax]) {
                idxMax = i;
            }
        }
        return idxMax;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double HARGA_PER_KG = 3000;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] setoran = inputSetoran(sc, n);
        tampilkanSetoran(setoran);

        double total = hitungTotal(setoran);
        System.out.println("\nTotal berat setoran: " + total + " kg");

        System.out.println("\n=== Saldo Setiap Nasabah ===");
        for (int i = 0; i < n; i++) {
            double saldo = hitungSaldo(setoran[i], HARGA_PER_KG);
            System.out.println("Nasabah " + (i + 1) + ": Rp" + String.format("%,.0f", saldo));
        }

        int idx = nasabahTerbanyak(setoran);
        System.out.println("\nSetoran terbesar: Nasabah ke-" + (idx + 1)
                + " (" + setoran[idx] + " kg)");

        sc.close();
    }
}