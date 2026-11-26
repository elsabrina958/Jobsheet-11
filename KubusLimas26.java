import java.util.Scanner;
public class KubusLimas26 {
    public static int luasPersegi(int s) {
        int Lp= s * s;
        return Lp;
    }

    public static int volumeKubus(int s) {
        int Vk = s * s * s;
        return Vk;
    }

    public static int luasPermukaanKubus(int s) {
        int Lpk = 6 * s *s;
        return Lpk;
    }

    public static double volumeLimasPersegi(int s, int t) {
        double Vlp = luasPersegi(s) * t / 3;
        return Vlp;   
    }
    

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int pilihan;

        do {
            System.out.println("\n===== MENU PERHITUNGAN =====");
            System.out.println("1. Luas Persegi");
            System.out.println("2. Volume Kubus");
            System.out.println("3. Luas Permukaan Kubus");
            System.out.println("4. Volume Limas Persegi");
            System.out.println("0. Keluar");
            System.out.print("Pilih menu: ");
            pilihan = sc.nextInt();

            switch (pilihan) {
                case 1:
                System.out.print("Masukkan sisi (s): ");
                int Lp = sc.nextInt();
                int luasPersegi = luasPersegi(Lp);
                System.out.println("Luas persegi: " +luasPersegi(Lp));
                break;
                case 2:
                System.out.println("Masukkan sisi (s): ");
                int Vk = sc.nextInt();
                int volumeKubus = volumeKubus(Vk);
                System.out.println("Volume kubus: " +volumeKubus(Vk));
                break;
                case 3:
                System.out.println("Masukkan sisi (s): ");
                int Lpk = sc.nextInt();
                int luasPermukaanKubus = luasPermukaanKubus(Lpk);
                System.out.println("Luas permukaan kubus: " +luasPermukaanKubus(Lpk));
                break;
                case 4:
                System.out.println("Masukkan sisi alas (s): ");
                int sLimas = sc.nextInt();
                System.out.println("Masukkan tinggi limas (t): ");
                int tLimas = sc.nextInt();
                // int Vlp = sc.nextInt();
                double volumeLimasPersegi = volumeLimasPersegi(sLimas, tLimas);
                System.out.println("Volume limas persegi: " +volumeLimasPersegi);
                break;
            }
        } while (pilihan != 0);
    }
}