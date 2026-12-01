import java.util.Scanner;

public class LuasLingkaranReturnValueParameter26 {
    static double luasLingkaran(double r) {
        double luas = Math.PI * r * r;
        return luas;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jari-jari: ");
        double r = sc.nextDouble();
        double L = luasLingkaran(r);
        System.out.println("Luas lingkaran: " + L);
    }
}