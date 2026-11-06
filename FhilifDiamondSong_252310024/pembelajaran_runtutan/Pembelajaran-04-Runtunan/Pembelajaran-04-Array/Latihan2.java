import java.util.Scanner;

public class Latihan2 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan jumlah array: ");
        int jumlah = input.nextInt();

        int[] x = new int[jumlah];

        for (int i = 0; i < x.length; i++) {
            System.out.print("Masukkan angka untuk indeks ke-" + i + ": ");
            x[i] = input.nextInt();
        }

        System.out.println("\nOutput Array:");
        for (int i = 0; i < x.length; i++) {
            System.out.println("x[" + i + "]=" + x[i]);
        }

        input.close();
    }
}