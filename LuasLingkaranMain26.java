import java.util.Scanner;

public class LuasLingkaranMain26 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan jari-jari: ");
        double r = sc.nextDouble();
        double luas = Math.PI * r * r;
        System.out.println("Luas lingkaran: " + luas);
    }
}