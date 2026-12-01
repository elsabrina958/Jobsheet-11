import java.util.Scanner;

public class LuasLingkaranVoidTanpaParameter26 {
    static void luasLingkaran() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jari-jari: ");
        double r = sc.nextDouble();
        double luas = Math.PI * r * r;
        System.out.println("Luas lingkaran: " + luas);
    }

    public static void main(String[] args) {
        luasLingkaran();
    }
}