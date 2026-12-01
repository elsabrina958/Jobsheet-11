import java.util.Scanner;

public class LuasLingkaranReturnValueTanpaParameter26 {
    static double luasLingkaran() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jari-jari: ");
        double r = sc.nextDouble();
        double luas = Math.PI * r * r;
        return luas;
    }

    public static void main(String[] args) {
        double L = luasLingkaran();
        System.out.println("Luas lingkaran: " + L);
    }
}